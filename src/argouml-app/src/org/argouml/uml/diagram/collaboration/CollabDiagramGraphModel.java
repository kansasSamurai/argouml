/* $Id$
 *****************************************************************************
 * Copyright (c) 2009-2012 Contributors - see below
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    tfmorris
 *****************************************************************************
 *
 * Some portions of this file was previously release using the BSD License:
 */

// Copyright (c) 1996-2006 The Regents of the University of California. All
// Rights Reserved. Permission to use, copy, modify, and distribute this
// software and its documentation without fee, and without a written
// agreement is hereby granted, provided that the above copyright notice
// and this paragraph appear in all copies.  This software program and
// documentation are copyrighted by The Regents of the University of
// California. The software program and documentation are supplied "AS
// IS", without any accompanying services from The Regents. The Regents
// does not warrant that the operation of the program will be
// uninterrupted or error-free. The end-user understands that the program
// was developed for research purposes and is advised not to rely
// exclusively on the program for any reason.  IN NO EVENT SHALL THE
// UNIVERSITY OF CALIFORNIA BE LIABLE TO ANY PARTY FOR DIRECT, INDIRECT,
// SPECIAL, INCIDENTAL, OR CONSEQUENTIAL DAMAGES, INCLUDING LOST PROFITS,
// ARISING OUT OF THE USE OF THIS SOFTWARE AND ITS DOCUMENTATION, EVEN IF
// THE UNIVERSITY OF CALIFORNIA HAS BEEN ADVISED OF THE POSSIBILITY OF
// SUCH DAMAGE. THE UNIVERSITY OF CALIFORNIA SPECIFICALLY DISCLAIMS ANY
// WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
// MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE. THE SOFTWARE
// PROVIDED HEREUNDER IS ON AN "AS IS" BASIS, AND THE UNIVERSITY OF
// CALIFORNIA HAS NO OBLIGATIONS TO PROVIDE MAINTENANCE, SUPPORT,
// UPDATES, ENHANCEMENTS, OR MODIFICATIONS.

package org.argouml.uml.diagram.collaboration;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.VetoableChangeListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.argouml.model.DeleteInstanceEvent;
import org.argouml.model.Model;
import org.argouml.uml.CommentEdge;
import org.argouml.uml.diagram.UMLMutableGraphSupport;
import org.tigris.gef.graph.GraphEdge;
import org.tigris.gef.graph.presentation.NetNode;
import org.tigris.gef.graph.presentation.NetPort;

/**
 * This class defines a bridge between the UML meta-model
 * representation of the design and the GraphModel interface used by GEF.
 * <p>
 * This class handles only UML Collaboration Diagrams.
 */
@SuppressWarnings({ "unchecked", "rawtypes" })
public class CollabDiagramGraphModel extends UMLMutableGraphSupport
    implements PropertyChangeListener, VetoableChangeListener {

    private static final Logger LOG = Logger.getLogger(CollabDiagramGraphModel.class.getName());

    private static final long serialVersionUID = -4895696235473642985L;

    /**
     * The interaction that is shown on the communication diagram.
     */
    private Object interaction;

    /**
     * @param collaboration the collaboration to be set for this diagram
     */
    public void setCollaboration(Object collaboration) {
        try {
            if (collaboration == null) {
                throw new IllegalArgumentException(
                    "A null collaboration was supplied");
            }
            if (!(Model.getFacade().isACollaboration(collaboration))) {
                throw new IllegalArgumentException(
                    "Expected a collaboration. The type received was "
                    + collaboration.getClass().getName());
            }
        } catch (IllegalArgumentException e) {
            LOG.log(Level.SEVERE, "Illegal Argument to setCollaboration", e);
            throw e;
        }
        setHomeModel(collaboration);
    }

    /**
     * Gets the interaction that is shown on the sequence diagram.
     * @return the interaction of the diagram.
     */
    private Object getInteraction() {
        if (interaction == null) {
            interaction =
                Model.getCollaborationsFactory().buildInteraction(
                    getHomeModel());
            LOG.log(Level.FINE, "Interaction built.");
            Model.getPump().addModelEventListener(this, interaction);
        }
        return interaction;
    }

    ////////////////////////////////////////////////////////////////
    // GraphModel implementation


    /*
     * Return all ports on node or edge.
     *
     * @see org.tigris.gef.graph.GraphModel#getPorts(java.lang.Object)
     */
    @Override
    public List<NetPort> getPorts(Object nodeOrEdge) {
        if (Model.getFacade().isAClassifierRole(nodeOrEdge)) {
            List<NetPort> result = new ArrayList<>();
            result.add((NetPort) nodeOrEdge);
            return result;
        }
        return Collections.emptyList();
    }

    @Override
    public List<NetPort> getNodePorts(NetNode node) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<NetPort> getEdgePorts(GraphEdge nodeOrEdge) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void changeConnectedNode(NetNode newNode, NetNode oldNode, GraphEdge edge, boolean isSource) {
        // TODO Auto-generated method stub
        
    }

    /*
     * Return the node or edge that owns the given port.
     *
     * @see org.tigris.gef.graph.BaseGraphModel#getOwner(java.lang.Object)
     */
    @Override
    public NetNode getOwner(NetPort port) {
        return port.getParentNode(); // 0.14 need to test this because it used to return the port object itself
    }

    /*
     * Return all edges going to given port.
     *
     * @see org.tigris.gef.graph.GraphModel#getInEdges(java.lang.Object)
     */
    @Override
    public List<GraphEdge> getInEdges(NetPort port) {

        if (Model.getFacade().isAClassifierRole(port)) {
            Object cr = port;
            Collection<GraphEdge> ends = Model.getFacade().getAssociationEnds(cr);
            if (ends == null) {
                return Collections.emptyList();
            }
            List<GraphEdge> result = new ArrayList<>();
            for (Object end : ends) {
                result.add((GraphEdge) Model.getFacade().getAssociation(end));
            }
        }
        return Collections.emptyList();
    }

    /*
     * Return all edges going from given port.
     *
     * @see org.tigris.gef.graph.GraphModel#getOutEdges(java.lang.Object)
     */
    @Override
    public List<GraphEdge> getOutEdges(NetPort port) {
        return Collections.emptyList();
    }

    ////////////////////////////////////////////////////////////////
    // MutableGraphModel implementation

    /*
     * Return true if the given object is a valid node in this graph.
     *
     * @see org.tigris.gef.graph.MutableGraphModel#canAddNode(java.lang.Object)
     */
    @Override
    public boolean canAddNode(NetNode node) {
        if (node == null) {
            return false;
        }
        if (Model.getFacade().isAAssociation(node) && !Model.getFacade().isANaryAssociation(node)) {
            // A binary association is not a node so reject.
            return false;
        }

        if (containsNode(node)) {
            return false;
        }
        return (Model.getFacade().isAClassifierRole(node)
                || Model.getFacade().isAMessage(node)
                || Model.getFacade().isAComment(node));
    }

    /*
     * Return true if the given object is a valid edge in this graph.
     *
     * @see org.tigris.gef.graph.MutableGraphModel#canAddEdge(java.lang.Object)
     */
    @Override
    public boolean canAddEdge(GraphEdge edge)  {
	if (edge == null) {
            return false;
        }
        if (containsEdge(edge)) {
            return false;
        }
        Object end0 = null;
        Object end1 = null;
        if (Model.getFacade().isAConnector(edge)) {
            Collection conns = Model.getFacade().getConnections(edge);
            Iterator iter = conns.iterator();
            if (conns.size() < 2) {
                return false;
            }
            Object associationEndRole0 = iter.next();
            Object associationEndRole1 = iter.next();
            if (associationEndRole0 == null || associationEndRole1 == null) {
                return false;
            }
            end0 = Model.getFacade().getLifeline(associationEndRole0);
            end1 = Model.getFacade().getLifeline(associationEndRole1);
        } else if (Model.getFacade().isAAssociationRole(edge)) {
            Collection conns = Model.getFacade().getConnections(edge);
            Iterator iter = conns.iterator();
            if (conns.size() < 2) {
                return false;
            }
            Object associationEndRole0 = iter.next();
            Object associationEndRole1 = iter.next();
            if (associationEndRole0 == null || associationEndRole1 == null) {
                return false;
            }
            end0 = Model.getFacade().getType(associationEndRole0);
            end1 = Model.getFacade().getType(associationEndRole1);
        } else if (Model.getFacade().isAGeneralization(edge)) {
            Object gen = /* (MGeneralization) */ edge;
            end0 = Model.getFacade().getGeneral(gen);
            end1 = Model.getFacade().getSpecific(gen);
        } else if (Model.getFacade().isADependency(edge)) {
            Collection clients = Model.getFacade().getClients(edge);
            Collection suppliers = Model.getFacade().getSuppliers(edge);
            if (clients == null || clients.isEmpty() || suppliers == null || suppliers.isEmpty()) {
                return false;
            }
            end0 = clients.iterator().next();
            end1 = suppliers.iterator().next();
        } else if (edge instanceof CommentEdge) {
            end0 = ((CommentEdge) edge).getSource();
            end1 = ((CommentEdge) edge).getDestination();
        } else {
            return false;
        }

        // Both ends must be defined and nodes that are on the graph already.
        if (end0 == null || end1 == null) {
            LOG.log(Level.SEVERE, "Edge rejected. Its ends are not attached to anything");
            return false;
        }

        if (!containsNode((NetNode) end0) && !containsEdge((GraphEdge) end0)) {
            LOG.log(Level.SEVERE,
                    "Edge rejected. Its source end is attached to " + end0 + " but this is not in the graph model");
            return false;
        }
        if (!containsNode((NetNode) end1) && !containsEdge((GraphEdge) end1)) {
            LOG.log(Level.SEVERE, "Edge rejected. Its destination end is attached to " + end1
                    + " but this is not in the graph model");
            return false;
        }

        return true;
    }

    /*
     * Add the given node to the graph, if valid.
     *
     * @see org.tigris.gef.graph.MutableGraphModel#addNode(java.lang.Object)
     */
    @Override
    public void addNode(NetNode node) {
        LOG.log(Level.FINE, "adding MClassifierRole node!!");
        if (!canAddNode(node)) {
            return;
        }
        getNodes().add(node);
        // TODO: assumes public, user pref for default visibility?
        if (Model.getFacade().isAClassifier(node)) {
            Model.getCoreHelper().addOwnedElement(getHomeModel(), node);
            // ((MClassifier)node).setNamespace(_collab.getNamespace());
        }

        fireNodeAdded(node);
    }

    /*
     * Add the given edge to the graph, if valid.
     *
     * @see org.tigris.gef.graph.MutableGraphModel#addEdge(java.lang.Object)
     */
    @Override
    public void addEdge(GraphEdge edge) {
        LOG.log(Level.FINE, "adding class edge!!!!!!");
        if (!canAddEdge(edge)) {
            return;
        }
        getEdges().add(edge);
        // TODO: assumes public
        if (Model.getFacade().isAModelElement(edge)
	    && Model.getFacade().getNamespace(edge) == null) {
            Model.getCoreHelper().addOwnedElement(getHomeModel(), edge);
        }
        fireEdgeAdded(edge);
    }

    /*
     * @see org.tigris.gef.graph.MutableGraphModel#addNodeRelatedEdges(java.lang.Object)
     */
    @Override
    public void addNodeRelatedEdges(NetNode node) {
        super.addNodeRelatedEdges(node);

        if (Model.getFacade().isAClassifier(node)) {
            Collection ends = Model.getFacade().getAssociationEnds(node);
            for (Object end : ends) {
                if (canAddEdge((GraphEdge) Model.getFacade().getAssociation(end))) {
                    addEdge((GraphEdge) Model.getFacade().getAssociation(end));
                }
            }
        }
        if (Model.getFacade().isAGeneralizableElement(node)) {
            Collection generalizations = Model.getFacade().getGeneralizations(node);
            for (Object generalization : generalizations) {
                if (canAddEdge((GraphEdge) generalization)) {
                    addEdge((GraphEdge) generalization);
                    return;
                }
            }
            Collection specializations = Model.getFacade().getSpecializations(node);
            for (Object specialization : specializations) {
                if (canAddEdge((GraphEdge) specialization)) {
                    addEdge((GraphEdge) specialization);
                    return;
                }
            }
        }
        if (Model.getFacade().isAModelElement(node)) {
            Collection dependencies = new ArrayList(Model.getFacade().getClientDependencies(node));
            dependencies.addAll(Model.getFacade().getSupplierDependencies(node));
            for (Object dependency : dependencies) {
                if (canAddEdge((GraphEdge) dependency)) {
                    addEdge((GraphEdge) dependency);
                    return;
                }
            }
        }
    }

    /*
     * Return true if the two given ports can be connected by a
     * kind of edge to be determined by the ports.
     *
     * @see org.tigris.gef.graph.MutableGraphModel#canConnect(java.lang.Object,
     * java.lang.Object)
     */
    @Override
    public boolean canConnect(NetPort fromP, NetPort toP) {
        if ((Model.getFacade().isAClassifierRole(fromP)) 
                && (Model.getFacade().isAClassifierRole(toP))) {
            return true;
        }
        return false;
    }

    ////////////////////////////////////////////////////////////////
    // VetoableChangeListener implementation

    /*
     * @see java.beans.VetoableChangeListener#vetoableChange(java.beans.PropertyChangeEvent)
     */
    public void vetoableChange(PropertyChangeEvent pce) {

    if ("ownedElement".equals(pce.getPropertyName())) {
        List oldOwned = (List) pce.getOldValue();
        Object eo = /* (MElementImport) */ pce.getNewValue();
        Object me = Model.getFacade().getModelElement(eo);
        if (oldOwned.contains(eo)) {

            LOG.log(Level.FINE, "model removed {0}", me);

            if (Model.getFacade().isAClassifier(me)) {
                removeNode((NetNode) me);
            }
            if (Model.getFacade().isAMessage(me)) {
                removeNode((NetNode) me);
            }
            if (Model.getFacade().isAAssociation(me)) {
                removeEdge((GraphEdge) me);
            }
        } else {
            LOG.log(Level.FINE, "model added {0}", me);
        }
    }
}

    /**
     * In UML1.4 the sequence diagram is owned by a collaboration.
     * In UML2 it is owned by an Interaction (which might itself be owned by a
     * collaboration or some other namespace)
     * @return the owner of the sequence diagram
     */
    public Object getOwner() {
        if (Model.getFacade().getUmlVersion().charAt(0) == '1') {
            return getHomeModel();
        } else {
            return getInteraction();
        }
    }

    /**
     * Look for delete events of the interaction that this diagram
     * represents. Null our interaction reference if detected.
     * @param evt the property change event
     */
    public void propertyChange(PropertyChangeEvent evt) {
        if (evt instanceof DeleteInstanceEvent
                && evt.getSource() == interaction) {
            Model.getPump().removeModelEventListener(this, interaction);
            interaction = null;
        }
    }

} /* end class CollabDiagramGraphModel */
