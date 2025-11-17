package org.argouml.sandbox;

import java.awt.Color;
import java.awt.Font;
import java.awt.Rectangle;

import org.tigris.gef.presentation.Fig;
import org.tigris.gef.presentation.FigCircle;
import org.tigris.gef.presentation.FigNode;
import org.tigris.gef.presentation.FigRect;
import org.tigris.gef.presentation.FigText;

/**
 * A custom Fig(ure) for the CustomNode objects.
 * <p>
 * Contains a rectangle bounding two circles.
 * This is just arbitrary in order to research how to simply
 * create custom Fig's.
 * 
 * @author rwellman
 *
 */
public class FigCustomNode extends FigNode {

    /** Outer Rectangle */
    private FigRect rect;

    /** "Source" Port */
    private FigCircle c1;

    /** "Destination" Port */
    private FigCircle c2;

    /** Label */
    private FigText figText;

    /** Base the geometry on a grid of 16 */
    private static final int grid = 16;

    private static final Font font = new Font("Segoe UI", Font.PLAIN, 14);

    private static final long serialVersionUID = 1L;

    public FigCustomNode(CustomNode o) {

        // 1. Set the model object reference
        super(o);

        // 2. Define the visual shape(s)

        // Outer Rectangle
        Rectangle r = new Rectangle(0, 0, grid*7, grid*5);
        rect = new FigRect(r);
        rect.setLineColor(Color.BLUE);
        rect.setFillColor(Color.LIGHT_GRAY);
        addFig(rect);

        // "Source" Port
        c1 = new FigCircle(grid,grid*2,grid*2,grid*2);
        addFig(c1);

        // "Destination" Port
        c2 = new FigCircle(grid*4,grid*2,grid*2,grid*2);
        addFig(c2);

        // 3. Define the label
        figText = new FigText(0, 0, grid*7, grid*5);
        figText.setWordWrap(true);
        figText.setText(o.getName());
        figText.setFont(font);
        figText.setMargin(0, 5, 2, 5);
        addFig(figText);

        // 4. Set the bounds for the FigNode itself
        setBounds(r);

    }

    /** Supports sandbox - may be useful in the bigger hierarchy later */
    public Fig getSourcePortFig() {
        return c1;
    }

    /** Supports sandbox - may be useful in the bigger hierarchy later */
    public Fig getDestinationPortFig() {
        return c2;
    }

}
