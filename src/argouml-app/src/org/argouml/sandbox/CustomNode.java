package org.argouml.sandbox;

import java.util.Hashtable;
import java.util.Objects;

import org.tigris.gef.base.Layer;
import org.tigris.gef.graph.presentation.NetNode;
import org.tigris.gef.graph.presentation.NetPort;
import org.tigris.gef.presentation.FigNode;

/**
 * A custom node to demonstrate creating custom application node types.
 * <p>
 * Has the following features:<br>
 * > A "name" property - displayed visually by FigCustomNode<br>
 * 
 * @author rwellman
 *
 */
public class CustomNode extends NetNode {

    /** A string/name to display in the figure */
    private String name;

    private static final long serialVersionUID = 1L;

    public CustomNode() {
        this("node");
    }

    public CustomNode(String name) {
        super();

        this.name = name;
        this.addPort(new NetPort(this));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        CustomNode other = (CustomNode) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    @SuppressWarnings("rawtypes")
    public void initialize(Hashtable arg0) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public FigNode makePresentation(Layer layer) {
        FigCustomNode fig = new FigCustomNode(this); 
        return fig;
    }

    @Override
    public String getId() {
        // TODO Auto-generated method stub
        return "1";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "label";
    }

}
