package org.argouml.sandbox;

import java.awt.BorderLayout;

import javax.swing.JPanel;

import org.jwellman.foundation.Foundation;
import org.tigris.gef.base.Editor;
import org.tigris.gef.base.Globals;
import org.tigris.gef.base.Layer;
import org.tigris.gef.base.LayerManager;
import org.tigris.gef.base.LayerPerspective;
import org.tigris.gef.graph.presentation.DefaultGraphModel;
import org.tigris.gef.graph.presentation.JGraphFrame;
import org.tigris.gef.util.Localizer;
import org.tigris.gef.util.ResourceLoader;

/**
 * A proof of concept to learn the basics of using GEF.
 * <p>
 * NOTE:  As of NOV 2025, this small app does not use ANY dependencies
 * from ArgoUML and could thus be in its own project.  However, the goal
 * is to eventually use some Argo concepts in either this class or a
 * possible future subclass to continue to prove out the features of 
 * both GEF and Argo.
 * 
 * @author rwellman
 *
 */
public class Sandbox {

    public static void main( String[] args ) {
        new Sandbox().startup(false, args);
    }

    public void start( String[] args ) {
        this.startup(true, args);
    }

    private Sandbox startup(boolean asMain, String[] args) {
        final Foundation f = Foundation.init();

        JPanel p = new JPanel(new BorderLayout());

        f.showGUI(p);

        this.gefStartupTwo();

        return this;
    }

    /**
     * This is a modification of startupOne. It attempts to setup the graph
     * and user interface and THEN add model elements (nodes and edges).
     * This more closely emulates what would happen in a real application
     * and takes advantage of the listeners and callbacks to correctly
     * wire objects and display them (hopefully).
     */
    private void gefStartupTwo() {
        try {
              // 1. Initialize GEF (Necessary boilerplate)
              // 2. Create Model and Presentation
              // 3. Create and set the Factory (the crucial link)
              // 4. Create the Graph Editor and link the model
              // 5. Add custom Nodes and Edges to the Model
              // 6. Set the initial positions (Manual step!)
              // You MUST set the bounds for the Figs, as the model objects are just data.
              // 7. Create the JGraphFrame and display the editor

            // 1. Initialize GEF (Necessary boilerplate)

            // 1.a. Text (menus, buttons, etc.)
            Localizer.addResource("GefBase", "org.tigris.gef.base.BaseResourceBundle");

            // 1.b. Resources (mainly graphics/images)
            ResourceLoader.addResourceLocation("/org/tigris/gef/Images");
            ResourceLoader.addResourceExtension("gif");

            // 1.c. Create the User Interface
            JGraphFrame jg = new JGraphFrame();
            logObject(jg.getGraph());
            logObject(jg.getGraph().getEditor());
            logObject(jg.getGraphNodeRenderer());
            logObject(jg.getGraphEdgeRenderer());

            // 2. Create Model (and give it to the view)
            DefaultGraphModel model = new DefaultGraphModel();
            jg.setGraphModel(model);

            // 3. Create and set the factory (the crucial link)
            FigFactory dr = new FigFactory();
            jg.setGraphNodeRenderer(dr);
            jg.setGraphEdgeRenderer(dr);

            // 4. Create the Graph Editor and link the model
            // This is not necessary because we are using JGraphFrame which does it for us
//          Editor editor = Globals.curEditor();
//          editor.setGraphModel(graphModel);
            Editor editor = jg.getGraph().getEditor();
            Editor ce = Globals.curEditor(); // are these equal?
            logString("global editor? - ", Boolean.toString(ce.equals(editor)));

            LayerPerspective figLayer = new LayerPerspective("Fig Layer", model);
            figLayer.setGraphNodeRenderer(dr);
            figLayer.setGraphEdgeRenderer(dr);
            // figLayer.allowNetClass(MyEdge.class); // maybe use this later but not yet

            LayerManager laymang = editor.getLayerManager();
            laymang.addLayer(figLayer, true);
            logObject(laymang);
            logString("activeLayer: ", laymang.getActiveLayer().getName());

            // this is taken from CmdAdjustGrid... Sets grid to a particular type/view
            Layer grid = ce.getLayerManager().findLayerNamed("Grid");
            if (grid != null) {
                grid.adjust(); grid.adjust(); grid.adjust(); 
            }

            // this is taken from CmdAdjustGuide... Sets guide to snap mode 
            editor.getGuide().adjust();

            // test section
//            Object o1 = a.getOwner();
//            Object o2 = b.getOwner();
//            Object o3 = parentFig.getOwner();

            jg.setVisible(true);

            // 5. Add custom Nodes and Edges to the Model
            CustomNode nodeModelA = new CustomNode();
            model.addNode(nodeModelA);
            CustomNode nodeModelB = new CustomNode("Longer name");
            // CustomNode nodeModelB = new CustomNode("Longer name that is wider than the node"); //("node with a long name that is wider than the figure");
            model.addNode(nodeModelB);
            CustomNode nodeModelC = new CustomNode();
            model.addNode(nodeModelC);

            CustomEdge edge1 = new CustomEdge();
            edge1.connect(model, nodeModelA.getPort(0), nodeModelB.getPort(0));
            model.addEdge(edge1);

            CustomEdge edge2 = new CustomEdge();
            edge2.connect(model, nodeModelB.getPort(0), nodeModelC.getPort(0));
            model.addEdge(edge2);

            // 6. Set the initial positions of the Fig's (Manual step!)
            // This is being done in the FigFactory (which probably 
            // emulates a real application just a little better
            // since positioning of the elements is independent
            // of the elements themselves).

        } catch (Exception e) {
            System.out.println("Exception starting JGraph");
            e.printStackTrace();
        }
    }

    /**
     * This algorithm mostly works.  The one issue it has is that my edges
     * are not drawn until I drag a node and force the editor to repaint.
     */
    @SuppressWarnings("unused")
    private void gefStartupOne() {
        try {
            // 1. Initialize GEF (Necessary boilerplate)
            // thought these might help display toolbar icons but not working yet?...
            Localizer.addResource("GefBase", "org.tigris.gef.base.BaseResourceBundle");
            Localizer.addResource("GefPres", "org.tigris.gef.presentation.PresentationResourceBundle");

            JGraphFrame jg = new JGraphFrame();

            logObject(jg.getGraph());
            logObject(jg.getGraph().getEditor());
            logObject(jg.getGraphNodeRenderer());
            logObject(jg.getGraphEdgeRenderer());

            FigFactory dr = new FigFactory();
            jg.setGraphNodeRenderer(dr);
            jg.setGraphEdgeRenderer(dr);

            CustomNode nodeModelA = new CustomNode();
            CustomNode nodeModelB = new CustomNode("node with a long name");
            CustomNode nodeModelC = new CustomNode();
            CustomEdge edge1 = new CustomEdge();
            CustomEdge edge2 = new CustomEdge();

            DefaultGraphModel model = new DefaultGraphModel();
            model.addNode(nodeModelA);
            model.addNode(nodeModelB);
            model.addEdge(edge1);
            model.addEdge(edge2);
            edge1.connect(model, nodeModelA.getPort(0), nodeModelB.getPort(0));
            edge2.connect(model, nodeModelB.getPort(0), nodeModelC.getPort(0));
//            edge.setSourcePort(nodeModelA.getPort(0));
//            edge.setDestPort(nodeModelB.getPort(0));

            // FigGroup is NOT necessary to export as PGML
            // (but for some reason I cannot export my custom Fig's?)
//            FigGroup parentFig = new FigGroup();
//            parentFig.addFig(a);
//            parentFig.addFig(b);

            Editor editor = jg.getGraph().getEditor();
            Editor ce = Globals.curEditor(); // are these equal?
            logString("global editor? - ", Boolean.toString(ce.equals(editor)));

            FigCustomNode a = (FigCustomNode) dr.getFigNodeFor(nodeModelA, 0, 0, null);
                a.setLocation(50, 50);
            FigCustomNode b = (FigCustomNode) dr.getFigNodeFor(nodeModelB, 0, 0, null);
                b.setLocation(200, 50);
            FigCustomNode c = (FigCustomNode) dr.getFigNodeFor(nodeModelB, 0, 0, null);
                c.setLocation(350, 50);
            /* For correct functionality it appears you have to set both the
             * FigNode and the FigPort. Notes:
             * 1) You CAN set both xFigNode and xFigPort to the same Fig.
             *    We simply do it differently here to show what it looks like
             *    when you set them to different Figs.
             * 2) You CAN set just the FigPort and it won't throw exceptions
             *    but it does not render.
             * 3) You CANNOT set just the FigNode... it will throw exceptions
             * 
             * Further, I need to document this better but... we are doing this
             * manually because this app is a manual proof of concept. i.e.
             * our application does not have the full wiring to create graph
             * elements through the UI.
             * ArgoUML accomplishes all this via the ***DiagramRenderer and
             * callbacks to the Model/UMLModel 
             */
            FigCustomEdge e1 = (FigCustomEdge) dr.getFigEdgeFor(edge1, null);
            FigCustomEdge e2 = (FigCustomEdge) dr.getFigEdgeFor(edge2, null);
// The comment above refers to this sequence of lines but I have moved them into
// FigMyEdge to allow re-use.
//            e.setSourceFigNode(a);
//            e.setSourcePortFig(a.getDestinationPortFig());
//            e.setDestFigNode(b);
//            e.setDestPortFig(b.getSourcePortFig());
            e1.connect(a, b);
            e2.connect(b, c);
            // The following does NOT seem to solve the "render edge" issue
            // e1.calcBounds(); e2.calcBounds();

            Layer figLayer = new LayerPerspective("Fig Layer", model); 
            // figLayer.add(parentFig);
            figLayer.add(a);
            figLayer.add(b);
            figLayer.add(c);
            figLayer.add(e1);
            figLayer.add(e2); 
            // The following does NOT seem to solve the "render edge" issue
            // e1.calcBounds(); e2.calcBounds();

            LayerManager laymang = editor.getLayerManager();
            laymang.addLayer(figLayer, true);

            logObject(laymang);
            logString("activeLayer: ", laymang.getActiveLayer().getName());

            // this is taken from CmdAdjustGrid... Sets grid to a particular type/view
            Layer grid = ce.getLayerManager().findLayerNamed("Grid");
            if (grid != null) {
                grid.adjust(); grid.adjust(); grid.adjust(); 
            }

            // this is taken from CmdAdjustGuide... Sets guide to snap mode 
            editor.getGuide().adjust();

            // test section
//            Object o1 = a.getOwner();
//            Object o2 = b.getOwner();
//            Object o3 = parentFig.getOwner();

            // Set the model and show the frame/ui
            jg.setGraphModel(model);
            jg.setVisible(true);
            // The following does NOT seem to solve the "render edge" issue
            // editor.damageAll();
            // The following does NOT seem to solve the "render edge" issue
            // e1.calcBounds(); e2.calcBounds();


        } catch (Exception e) {
            System.out.println("Exception starting JGraph");
            e.printStackTrace();
        }
    }

    private void logString(String string, String name) {
        System.out.println(string + name);
    }

    private void logObject(Object o) {
        String classname = (o==null) ? "null" : o.getClass().toString();
        System.out.println("" + classname);
    }

}
