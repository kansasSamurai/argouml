package org.argouml.sandbox;

import org.tigris.gef.base.Layer;
import org.tigris.gef.graph.presentation.NetEdge;
import org.tigris.gef.presentation.FigEdge;

public class CustomEdge extends NetEdge {

    private static final long serialVersionUID = 1L;

    public CustomEdge() {}

    @Override
    public FigEdge makePresentation(Layer lay) {
        throw new RuntimeException("Illegal attempt to call makeEdgeFig() - consult stacktrace");
/* This callback should NOT be what creates the Fig for this model element!!
 * See my argo documentation but... the diagram's edge renderer technique
 * is what we want to use so throw an exception if the code gets here.
 */
//        FigEdgeLine e = new FigEdgeLine();
//        e.setSourcePortFig(e);
//        return e;
    }

    @Override
    public String getId() {
        // TODO Auto-generated method stub
        return "1";
    }
}