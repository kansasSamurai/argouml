package org.argouml.sandbox;

import java.awt.Color;

import org.tigris.gef.presentation.Fig;
import org.tigris.gef.presentation.FigEdgeLine;

public class FigCustomEdge extends FigEdgeLine {

    private static final long serialVersionUID = 1L;

    public FigCustomEdge(CustomEdge edge) {
        super();

        setOwner(edge);
        setLineWidth(2);
        setLineColor(Color.RED);
    }

    /**
     * Construct a new Fig for a MyEdge model object.
     * 
     * @param sourcePortFig null in our implementation
     * @param destPortFig null in our implementation
     * @param sourceFigNode the Fig for the source node(NetNode)
     * @param destFigNode the Fig for the destination node(NetNode)
     * @param edge the model object this Fig represents
     */
    public FigCustomEdge(Fig sourcePortFig, Fig destPortFig, 
            FigCustomNode sourceFigNode, FigCustomNode destFigNode, CustomEdge edge) {

        setOwner(edge);
        setLineWidth(2);
        setLineColor(Color.RED);

        this.connect(sourceFigNode, destFigNode);
    }

    /**
     * After creation, the FigEdge needs to be told which FigNodes it connects. 
     * This is often handled in the FigEdge's constructor when it sets its owner, 
     * but you may need an explicit method call if your GEF fork requires it.
     * 
     * @param start
     * @param end
     */
    public void connect(FigCustomNode start, FigCustomNode end) {
        this.setSourceFigNode(start);
        this.setSourcePortFig(start.getDestinationPortFig());
        this.setDestFigNode(end);
        this.setDestPortFig(end.getSourcePortFig());
    }

    // FigEdgeLine has makeEdgeFor which creates a FigLine
    /* Ugh... this is the stacktrace/call stack for when a new edge
     * is added to the model - i.e. it ends up here via the constructor:
         java.lang.RuntimeException: Illegal attempt to call makeEdgeFig() - consult stacktrace
            at org.argouml.sandbox.FigMyEdge.makeEdgeFig(FigMyEdge.java:56)
            at org.tigris.gef.presentation.FigEdge.<init>(FigEdge.java:114)
            at org.tigris.gef.presentation.FigEdgeLine.<init>(FigEdgeLine.java:41)
            at org.argouml.sandbox.FigMyEdge.<init>(FigMyEdge.java:29)
            at org.argouml.sandbox.Sandbox$DiagramRenderer.getFigEdgeFor(Sandbox.java:388)
            at org.tigris.gef.base.LayerPerspective.edgeAdded(LayerPerspective.java:259)
            at org.tigris.gef.graph.MutableGraphSupport.fireEdgeAdded(MutableGraphSupport.java:361)
            at org.tigris.gef.graph.MutableGraphSupport.addEdge(MutableGraphSupport.java:420)
            at org.tigris.gef.graph.presentation.DefaultGraphModel.addEdge(DefaultGraphModel.java:270)
     * 
     */
    protected Fig makeEdgeFig() {
        return super.makeEdgeFig();
//        throw new RuntimeException("Illegal attempt to call makeEdgeFig() - consult stacktrace");
//        Fig f = super.makeEdgeFig();
//        f.setLineColor(Color.GREEN);
//        return f;
    }

    public void computeRouteImpl() {
        super.computeRouteImpl();
    }

    public void calcBounds() {
        super.calcBounds();
    }

}
