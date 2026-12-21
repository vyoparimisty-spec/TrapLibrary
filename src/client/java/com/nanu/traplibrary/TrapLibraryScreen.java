
package com.nanu.traplibrary;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Map;

public class TrapLibraryScreen extends Screen {

    private static final int BACKGROUND = 0xFF090F1B;
    private static final int PANEL = 0xFF111C2D;
    private static final int PANEL_LIGHT = 0xFF17263B;
    private static final int BORDER = 0xFF263B55;
    private static final int CYAN = 0xFF39D9F2;
    private static final int BLUE = 0xFF398BFF;
    private static final int WHITE = 0xFFEAF3FF;
    private static final int MUTED = 0xFF8FA5BD;
    private static final int GREEN = 0xFF45D6A0;

    private List<Blueprint> blueprints;
    private int selectedIndex = 0;

    private int sidebarX;
    private int sidebarWidth;
    private int contentX;
    private int contentWidth;
    private int detailsX;
    private int detailsWidth;

    public TrapLibraryScreen() {
        super(Component.literal("TRAP LIBRARY"));
    }

    @Override
    protected void init() {
        clearWidgets();

        blueprints = TrapBlueprintManager
            .getLibrary()
            .getAll();

        if (selectedIndex >= blueprints.size()) {
            selectedIndex = 0;
        }

        int margin = 12;
        int gap = 10;

        sidebarX = margin;
        sidebarWidth = Math.max(105, Math.min(155, width / 5));

        detailsWidth = Math.max(125, Math.min(185, width / 4));

        contentX = sidebarX + sidebarWidth + gap;
        detailsX = width - detailsWidth - margin;

        contentWidth = Math.max(
            90,
            detailsX - contentX - gap
        );

        int closeWidth = 75;

        addRenderableWidget(
            Button.builder(
                Component.literal("CLOSE"),
                button -> onClose()
            ).bounds(
                width - margin - closeWidth,
                17,
                closeWidth,
                22
            ).build()
        );

        for (int i = 0; i < blueprints.size(); i++) {
            final int index = i;

            addRenderableWidget(
                Button.builder(
                    Component.literal(
                        String.format("%02d  %s",
                            i + 1,
                            blueprints.get(i).getName()
                        )
                    ),
                    button -> selectedIndex = index
                ).bounds(
                    sidebarX + 7,
                    108 + i * 36,
                    sidebarWidth - 14,
                    29
                ).build()
            );
        }
    }

    private Blueprint getSelectedBlueprint() {
        if (blueprints == null || blueprints.isEmpty()) {
            return null;
        }

        return blueprints.get(selectedIndex);
    }

    private void panel(
        GuiGraphicsExtractor g,
        int x,
        int y,
        int w,
        int h
    ) {
        g.fill(x, y, x + w, y + h, BORDER);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, PANEL);
    }

    private void accentLine(
        GuiGraphicsExtractor g,
        int x,
        int y,
        int w
    ) {
        g.fill(x, y, x + w, y + 2, CYAN);
    }

    private void text(
        GuiGraphicsExtractor g,
        String value,
        int x,
        int y,
        int color
    ) {
        g.text(font, value, x, y, color);
    }

    private void heading(
        GuiGraphicsExtractor g,
        String value,
        int x,
        int y
    ) {
        text(g, value, x, y, CYAN);
    }

    private void drawHeader(GuiGraphicsExtractor g) {
        g.fill(0, 0, width, height, BACKGROUND);

        g.fill(0, 0, width, 55, PANEL);
        g.fill(0, 54, width, 56, BORDER);

        g.fill(14, 14, 18, 39, CYAN);

        text(
            g,
            "TRAP",
            27,
            12,
            WHITE
        );

        text(
            g,
            "LIBRARY",
            27,
            25,
            CYAN
        );

        text(
            g,
            "BLUEPRINT MANAGEMENT SYSTEM",
            125,
            21,
            MUTED
        );

        text(
            g,
            "FABRIC  /  26.2",
            Math.max(125, width - 175),
            43,
            MUTED
        );
    }

    private void drawSidebar(GuiGraphicsExtractor g) {
        int y = 67;
        int h = height - 82;

        panel(g, sidebarX, y, sidebarWidth, h);
        accentLine(g, sidebarX, y, sidebarWidth);

        heading(
            g,
            "LIBRARY",
            sidebarX + 10,
            y + 17
        );

        text(
            g,
            "BLUEPRINTS",
            sidebarX + 10,
            y + 43,
            MUTED
        );

        text(
            g,
            "ALL DESIGNS",
            sidebarX + 10,
            y + 69,
            WHITE
        );

        text(
            g,
            "COLLECTION",
            sidebarX + 10,
            y + 101,
            MUTED
        );

        text(
            g,
            "DESIGN COUNT",
            sidebarX + 10,
            height - 48,
            MUTED
        );

        text(
            g,
            String.valueOf(blueprints.size()),
            sidebarX + 10,
            height - 31,
            CYAN
        );
    }

    private void drawPreview(GuiGraphicsExtractor g) {
        int y = 67;
        int h = height - 82;

        panel(g, contentX, y, contentWidth, h);
        accentLine(g, contentX, y, contentWidth);

        heading(
            g,
            "BLUEPRINT VIEWPORT",
            contentX + 12,
            y + 17
        );

        text(
            g,
            "STRUCTURE OVERVIEW",
            contentX + 12,
            y + 36,
            MUTED
        );

        int viewX = contentX + 10;
        int viewY = y + 52;
        int viewW = contentWidth - 20;
        int viewH = Math.max(100, h - 125);

        g.fill(
            viewX,
            viewY,
            viewX + viewW,
            viewY + viewH,
            0xFF0B1422
        );

        drawGrid(
            g,
            viewX,
            viewY,
            viewW,
            viewH
        );

        Blueprint blueprint = getSelectedBlueprint();

        if (blueprint != null) {
            drawBlueprintLayout(
                g,
                blueprint,
                viewX,
                viewY,
                viewW,
                viewH
            );
        } else {
            text(
                g,
                "NO BLUEPRINTS AVAILABLE",
                viewX + 12,
                viewY + 20,
                MUTED
            );
        }

        text(
            g,
            "LAYER DATA",
            contentX + 12,
            height - 48,
            CYAN
        );

        text(
            g,
            "Top-down layout preview",
            contentX + 12,
            height - 31,
            MUTED
        );
    }

    private void drawGrid(
        GuiGraphicsExtractor g,
        int x,
        int y,
        int w,
        int h
    ) {
        int spacing = 20;

        for (int gx = x; gx < x + w; gx += spacing) {
            g.fill(
                gx,
                y,
                gx + 1,
                y + h,
                0xFF17263A
            );
        }

        for (int gy = y; gy < y + h; gy += spacing) {
            g.fill(
                x,
                gy,
                x + w,
                gy + 1,
                0xFF17263A
            );
        }
    }

    private void drawBlueprintLayout(
        GuiGraphicsExtractor g,
        Blueprint blueprint,
        int x,
        int y,
        int w,
        int h
    ) {
        int blueprintWidth = blueprint.getWidth();
        int blueprintDepth = blueprint.getDepth();

        if (blueprintWidth == 0 || blueprintDepth == 0) {
            text(
                g,
                "NO BLOCK DATA",
                x + 12,
                y + 15,
                MUTED
            );
            return;
        }

        int cell = Math.max(
            5,
            Math.min(
                22,
                Math.min(
                    (w - 30) / blueprintWidth,
                    (h - 30) / blueprintDepth
                )
            )
        );

        int totalW = blueprintWidth * cell;
        int totalH = blueprintDepth * cell;

        int startX = x + (w - totalW) / 2;
        int startY = y + (h - totalH) / 2;

        int minX = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;

        for (BlueprintLayer layer : blueprint.getLayers()) {
            for (BlueprintLayer.BlockEntry block : layer.getBlocks()) {
                minX = Math.min(minX, block.x());
                minZ = Math.min(minZ, block.z());
            }
        }

        for (BlueprintLayer layer : blueprint.getLayers()) {
            int color = layer.getLayerNumber() % 2 == 0
                ? BLUE
                : GREEN;

            for (BlueprintLayer.BlockEntry block : layer.getBlocks()) {
                int bx = startX + (block.x() - minX) * cell;
                int bz = startY + (block.z() - minZ) * cell;

                g.fill(
                    bx,
                    bz,
                    bx + cell - 1,
                    bz + cell - 1,
                    color
                );

                g.fill(
                    bx + 1,
                    bz + 1,
                    bx + cell - 2,
                    bz + cell - 2,
                    0xFF172B43
                );
            }
        }
    }

    private void drawDetails(GuiGraphicsExtractor g) {
        int y = 67;
        int h = height - 82;

        panel(g, detailsX, y, detailsWidth, h);
        accentLine(g, detailsX, y, detailsWidth);

        heading(
            g,
            "BLUEPRINT DATA",
            detailsX + 10,
            y + 17
        );

        Blueprint blueprint = getSelectedBlueprint();

        if (blueprint == null) {
            text(
                g,
                "Select a blueprint",
                detailsX + 10,
                y + 45,
                MUTED
            );
            return;
        }

        int currentY = y + 44;

        text(
            g,
            blueprint.getName(),
            detailsX + 10,
            currentY,
            WHITE
        );

        currentY += 23;

        text(
            g,
            "CATEGORY",
            detailsX + 10,
            currentY,
            MUTED
        );

        currentY += 14;

        text(
            g,
            blueprint.getCategory(),
            detailsX + 10,
            currentY,
            CYAN
        );

        currentY += 27;

        text(
            g,
            "DIMENSIONS",
            detailsX + 10,
            currentY,
            MUTED
        );

        currentY += 15;

        text(
            g,
            blueprint.getWidth()
                + " x "
                + blueprint.getDepth()
                + " x "
                + blueprint.getHeight(),
            detailsX + 10,
            currentY,
            WHITE
        );

        currentY += 25;

        text(
            g,
            "TOTAL BLOCKS",
            detailsX + 10,
            currentY,
            MUTED
        );

        currentY += 15;

        text(
            g,
            String.valueOf(blueprint.getTotalBlocks()),
            detailsX + 10,
            currentY,
            GREEN
        );

        currentY += 26;

        text(
            g,
            "MATERIALS",
            detailsX + 10,
            currentY,
            CYAN
        );

        currentY += 19;

        for (Map.Entry<String, Integer> entry
                : blueprint.getMaterials().entrySet()) {

            if (currentY > height - 55) {
                break;
            }

            String material = entry.getKey()
                .replace("minecraft:", "");

            text(
                g,
                material,
                detailsX + 10,
                currentY,
                WHITE
            );

            text(
                g,
                "x" + entry.getValue(),
                detailsX + detailsWidth - 35,
                currentY,
                CYAN
            );

            currentY += 16;
        }

        text(
            g,
            "LAYERS: " + blueprint.getLayers().size(),
            detailsX + 10,
            height - 43,
            MUTED
        );
    }

    @Override
    public void extractRenderState(
        GuiGraphicsExtractor graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        drawHeader(graphics);
        drawSidebar(graphics);
        drawPreview(graphics);
        drawDetails(graphics);

        super.extractRenderState(
            graphics,
            mouseX,
            mouseY,
            partialTick
        );
    }
}
