package org.argouml.sandbox;

import java.util.Map;

import org.tigris.gef.base.Layer;
import org.tigris.gef.graph.GraphEdgeRenderer;
import org.tigris.gef.graph.GraphModel;
import org.tigris.gef.graph.GraphNodeRenderer;
import org.tigris.gef.presentation.FigEdge;
import org.tigris.gef.presentation.FigNode;

@SuppressWarnings("rawtypes")
public class FigFactory implements GraphNodeRenderer, GraphEdgeRenderer {

    private static final long serialVersionUID = 1L;

    // This pseudo-simulates persistence of the layout so we can set locations of new nodes programmatically
    private static int grid = 16;
    private static int nodeCount = 0;
    private static int[] nodex = {grid * 3, grid * 12, grid * 21};

    @Override
    public FigNode getFigNodeFor(GraphModel model, Layer layer, Object node, Map arg3) {
        // This controls which layer gets which nodes
        if (layer.isNotActive())
            return null;

        if (node instanceof CustomNode) {
            System.out.println("Creating fig node, index " + nodeCount);

            FigCustomNode f = new FigCustomNode((CustomNode) node);
            f.setLocation(nodex[nodeCount++], grid * 3);
            f.setLocked(nodeCount == 1);
            return f;
        }

        return null;
    }

    @Override
    public FigNode getFigNodeFor(Object node, int arg1, int arg2, Map arg3) {
        if (node instanceof CustomNode)
            return new FigCustomNode((CustomNode) node);

        return null;
    }

    @Override
    /* This should be called by the diagram(?) when adding a new edge to the model */
    public FigEdge getFigEdgeFor(GraphModel model, Layer layer, Object e, Map map) {
        // the edge model should have source and dest ports already defined 
        // (which should allow access to source and dest nodes)
        // However, how do we get access to the associated Figs?

        // This controls which layer gets which nodes
        if (layer.isNotActive())
            return null;

        // Note:  A more "complete" application or example will likely have
        // many specific types of edges so the first step would be to determine
        // which type of edge are we dealing with.  Here, it will always be MyEdge
        CustomEdge edge = (CustomEdge)e;

        // 1. Get FigNodes and Ports (as shown above)
        FigCustomNode sourceFigNode = (FigCustomNode) layer.presentationFor(edge.getSourcePort().getParentNode());
        FigCustomNode destFigNode = (FigCustomNode) layer.presentationFor(edge.getDestPort().getParentNode());

        // 2. Use the FULL constructor to wire the edge:
        // These are normally required in the constructor but our FigMyEdge
        // class has the "smarts" to get the ports from the nodes so we just pass null.
        // Fig sourcePortFig = sourceFigNode.getSourcePortFig(); /* logic to get port fig from sourceFigNode */;
        // Fig destPortFig = destFigNode.getDestinationPortFig(); /* logic to get port fig from destFigNode */;
        FigEdge figEdge = new FigCustomEdge(
            null,                   // Fig s (the visual port)
            null,                   // Fig d (the visual port)
            sourceFigNode,          // FigNode sfn (the owner node fig)
            destFigNode,            // FigNode dfn (the owner node fig)
            edge                    // Object edge (the model object)
        );

        // 3. You may need to manually call this to force initial geometry calculation
        // Not needed for this application but leaving as a comment should it prove helpful in the future.
        // figEdge.calcBounds(); 

        return figEdge; // getFigEdgeFor(edge, map);
    }

    @Override
    public FigEdge getFigEdgeFor(Object edge, Map attributeMap) {
        CustomEdge e = (CustomEdge)edge;
        FigCustomEdge f =  new FigCustomEdge(e);
        return f;
    }

}
