/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.listacircularfx.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.util.Collections;
import java.util.List;

public class ListaCircularCanvas extends Canvas {

    private List<Integer> values = Collections.emptyList();

    private int highlightIndex = -1;

    private final double margin = 30;
    private final double nodeW = 90;
    private final double nodeH = 48;
    private final double spacing = 40;
    private final double baseY = 120;

    public ListaCircularCanvas() {
        setWidth(1200);
        setHeight(300);
    }

    public void setHighlightValue(int index) {
        this.highlightIndex = index;
    }

    public void clearHighlight() {
        this.highlightIndex = -1;
    }

    public void setValues(List<Integer> values) {
        this.values = (values == null) ? Collections.emptyList() : values;
        render();
    }

    public void render() {
        GraphicsContext g = getGraphicsContext2D();

        g.setFill(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setFill(Color.rgb(20, 20, 20));
        g.setFont(Font.font(16));
        g.fillText("Lista Circular Simple", margin, 28);

        if (values.isEmpty()) {
            g.setFill(Color.GRAY);
            g.setFont(Font.font(14));
            g.fillText("La lista está vacía", margin, baseY);
            return;
        }

        double x = margin;

        for (int i = 0; i < values.size(); i++) {
            drawNode(g, x, baseY, values.get(i));

            double midY = baseY + nodeH / 2;
            double x2 = x + nodeW + spacing;

            if (i < values.size() - 1) {
                g.setStroke(Color.rgb(60, 60, 60));
                g.setLineWidth(2);
                g.strokeLine(x + nodeW, midY, x2, midY);
                arrowHead(g, x + nodeW, midY, x2, midY);
            }

            x += nodeW + spacing;
        }

        // Flecha circular (tail → head)
        drawCircularArrow(g, margin, x - spacing);
    }

    private void drawNode(GraphicsContext g, double x, double y, int value) {
        double splitX = x + nodeW * 0.65;

        g.setStroke(Color.rgb(40, 40, 40));
        g.setLineWidth(2);
        g.strokeRoundRect(x, y, nodeW, nodeH, 16, 16);

        g.strokeLine(splitX, y, splitX, y + nodeH);

        g.setFill(Color.BLACK);
        g.setFont(Font.font(14));
        g.fillText(String.valueOf(value), x + 24, y + 30);

        g.setFill(Color.GRAY);
        g.setFont(Font.font(11));
        g.fillText("next", splitX + 6, y + 28);
    }

    private void drawCircularArrow(GraphicsContext g, double startX, double endX) {
        double yTop = baseY - 30;
        double yBottom = baseY + nodeH / 2;

        g.setStroke(Color.rgb(100, 100, 100));
        g.setLineWidth(2);

        // subir
        g.strokeLine(endX + nodeW, yBottom, endX + nodeW, yTop);
        // ir a la izquierda
        g.strokeLine(endX + nodeW, yTop, startX, yTop);
        // bajar
        g.strokeLine(startX, yTop, startX, yBottom);

        arrowHead(g, startX, yTop, startX, yBottom);

        g.setFill(Color.GRAY);
        g.setFont(Font.font(12));
        g.fillText("tail → head", startX + 6, yTop - 6);
    }

    private void arrowHead(GraphicsContext g, double x1, double y1, double x2, double y2) {
        double angle = Math.atan2(y2 - y1, x2 - x1);
        double len = 10;

        double a1 = angle - Math.PI / 8;
        double a2 = angle + Math.PI / 8;

        double ax1 = x2 - len * Math.cos(a1);
        double ay1 = y2 - len * Math.sin(a1);
        double ax2 = x2 - len * Math.cos(a2);
        double ay2 = y2 - len * Math.sin(a2);

        g.strokeLine(x2, y2, ax1, ay1);
        g.strokeLine(x2, y2, ax2, ay2);
    }
}
