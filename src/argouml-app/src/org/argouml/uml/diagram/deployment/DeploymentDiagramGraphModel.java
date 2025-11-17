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

// Copyright (c) 2003-2006 The Regents of the University of California. All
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

package org.argouml.uml.diagram.deployment;

import java.beans.PropertyChangeEvent;
import java.beans.VetoableChangeListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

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
 * This class handles only UML Deployment Diagrams.<p>
 *
 */
@SuppressWarnings({ "unchecked", "rawtypes" })
public class DeploymentDiagramGraphModel extends UMLMutableGraphSupport
    implements VetoableChangeListener {

    private static final Logger LOG = Logger.getLogger(DeploymentDiagramGraphModel.class.getName());

    static final long serialVersionUID = 1003748292917485298L;

    ////////////////////////////////////////////////////////////////
    // GraphModel implementation


    /*
     * @see org.tigris.gef.graph.GraphModel#getPorts(java.lang.Object)
     */
    @Override
    public List<NetPort> getPorts(Object nodeOrEdge) {
        final List<NetPort> res = new ArrayList<>();
        if (Model.getFacade().isANode(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }
        if (Model.getFacade().isANodeInstance(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }
        if (Model.getFacade().isAComponent(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }
        if (Model.getFacade().isAComponentInstance(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }
        if (Model.getFacade().isAClass(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }
        if (Model.getFacade().isAInterface(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }
        if (Model.getFacade().isAObject(nodeOrEdge)) {
            res.add((NetPort) nodeOrEdge);
        }

        return res;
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
        
    }

    /*
     * @see org.tigris.gef.graph.BaseGraphModel#getOwner(java.lang.Object)
     */
    @Override
    public NetNode getOwner(NetPort port) {
        return port.getParentNode(); // 0.14 need to test this because it used to return the port object itself
    }

    /*
     * @see org.tigris.gef.graph.GraphModel#getInEdges(java.lang.Object)
     */
    @Override
    public List<GraphEdge> getInEdges(NetPort port) {
        final List<GraphEdge> res = new ArrayList<>();
        if (Model.getFacade().isANode(port)) {
            Collection<GraphEdge> ends = Model.getFacade().getAssociationEnds(port);
            if (ends == null) {
                return Collections.emptyList();
            }
            for (Object end : ends) {
                res.add((GraphEdge) Model.getFacade().getAssociation(end));
            }
        }
        if (Model.getFacade().isANodeInstance(port)) {
            Object noi = port;
            Collection<GraphEdge> ends = Model.getFacade().getLinkEnds(noi);
            res.addAll(ends);
        }
        if (Model.getFacade().isAComponent(port)) {
            Collection<GraphEdge> ends = Model.getFacade().getAssociationEnds(port);
            if (ends == null) {
                return Collections.emptyList();
            }
            for (Object end : ends) {
                res.add((GraphEdge) Model.getFacade().getAssociation(end));
            }
        }
        if (Model.getFacade().isAComponentInstance(port)) {
            Object coi = port;
            Collection<GraphEdge> ends = Model.getFacade().getLinkEnds(coi);
            res.addAll(ends);
        }
        if (Model.getFacade().isAClass(port)) {
            Collection<GraphEdge> ends = Model.getFacade().getAssociationEnds(port);
            if (ends == null) {
                return Collections.emptyList();
            }
            for (Object end : ends) {
                res.add((GraphEdge) Model.getFacade().getAssociation(end));
            }
        }
        if (Model.getFacade().isAInterface(port)) {
            Collection<GraphEdge> ends = Model.getFacade().getAssociationEnds(port);
            if (ends == null) {
                return Collections.emptyList();
            }
            for (Object end : ends) {
                res.add((GraphEdge) Model.getFacade().getAssociation(end));
            }
        }
        if (Model.getFacade().isAObject(port)) {
            Object clo = port;
            Collection<GraphEdge> ends = Model.getFacade().getLinkEnds(clo);
            res.addAll(ends);
        }

        return res;
    }

    /*
     * @see org.tigris.gef.graph.GraphModel#getOutEdges(java.lang.Object)
     */
    @Override
    public List<GraphEdge> getOutEdges(NetPort port) {
        return Collections.emptyList();
    }

    ////////////////////////////////////////////////////////////////
    // MutableGraphModel implementation

    /*
     * @see org.tigris.gef.graph.MutableGraphModel#canAddNode(java.lang.Object)
     */
    @Override
    public boolean canAddNode(NetNode node) {
        if (node == null) {
            return false;
        }
        if (Model.getFacade().isAAssociation(node)
                && !Model.getFacade().isANaryAssociation(node)) {
            // A binary association is not a node so reject.
            return false;
        }
        if (containsNode(node)) {
            return false;
        }
        if (Model.getFacade().isAAssociation(node)) {
            Collection<GraphEdge> ends = Model.getFacade().getConnections(node);
            boolean canAdd = true;
            for (Object end : ends) {
                Object classifier = Model.getFacade().getClassifier(end);
                if (!containsNode((NetNode) classifier)) {
                    canAdd = false;
                    break;
                }
            }
            return canAdd;
        }
        return (Model.getFacade().isANode(node))
                || (Model.getFacade().isAComponent(node))
                || (Model.getFacade().isAClass(node))
                || (Model.getFacade().isAInterface(node))
                || (Model.getFacade().isAObject(node))
                || (Model.getFacade().isANodeInstance(node))
                || (Model.getFacade().isAComponentInstance(node)
                || (Model.getFacade().isAComment(node)));
    }

    /*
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
        Object end0 = null, end1 = null;
        if (edge instanceof CommentEdge) {
            end0 = ((CommentEdge) edge).getSource();
            end1 = ((CommentEdge) edge).getDestination();
        } else if (Model.getFacade().isAAssociationEnd(edge)) {
            end0 = Model.getFacade().getAssociation(edge);
            end1 = Model.getFacade().getType(edge);

            return (end0 != null
                    && end1 != null
                    && (containsEdge((GraphEdge) end0) || containsNode((NetNode) end0))
                    && containsNode((NetNode) end1));
        } else if (Model.getFacade().isARelationship(edge)) {
            end0 = Model.getCoreHelper().getSource(edge);
            end1 = Model.getCoreHelper().getDestination(edge);
        } else if (Model.getFacade().isALink(edge)) {
            end0 = Model.getCommonBehaviorHelper().getSource(edge);
            end1 = Model.getCommonBehaviorHelper().getDestination(edge);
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

        if (!containsNode((NetNode) end0)
                && !containsEdge((GraphEdge) end0)) {
            LOG.log(Level.SEVERE, "Edge rejected. Its source end is attached to "
                    + end0
                    + " but this is not in the graph model");
            return false;
        }
        if (!containsNode((NetNode) end1)
                && !containsEdge((GraphEdge) end1)) {
            LOG.log(Level.SEVERE, "Edge rejected. Its destination end is attached to "
                    + end1
                    + " but this is not in the graph model");
            return false;
        }

        return true;
    }


    /*
     * @see org.tigris.gef.graph.MutableGraphModel#addNode(java.lang.Object)
     */
    @Override
    public void addNode(NetNode node) {
        LOG.log(Level.FINE, "adding class node!!");
        if (!canAddNode(node)) {
            return;
        }
        getNodes().add(node);
        // TODO: assumes public, user pref for default visibility?
        //do I have to check the namespace here? (Toby)
        if (Model.getFacade().isAModelElement(node)
                && (Model.getFacade().getNamespace(node) == null)) {
            Model.getCoreHelper().addOwnedElement(getHomeModel(), node);
        }
        fireNodeAdded(node);
    }

    /*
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
                && !Model.getFacade().isAAssociationEnd(edge)) {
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
            for (Object ae : ends) {
                if (!Model.getFacade().isANaryAssociation(
                        Model.getFacade().getAssociation(ae))
                        && canAddEdge((GraphEdge) Model.getFacade().getAssociation(ae))) {
                    addEdge((GraphEdge) Model.getFacade().getAssociation(ae));
                }
                return;
            }
        }
        if (Model.getFacade().isAAssociation(node)) {
            Collection ends = Model.getFacade().getConnections(node);
            for (Object associationEnd : ends) {
                if (canAddEdge((GraphEdge) associationEnd)) {
                    addEdge((GraphEdge) associationEnd);
                }
            }
        }
        if (Model.getFacade().isAInstance(node)) {
            Collection ends = Model.getFacade().getLinkEnds(node);
            for (Object end : ends) {
                Object link = Model.getFacade().getLink(end);
                if (canAddEdge((GraphEdge) link)) {
                    addEdge((GraphEdge) link);
                }
                return;
            }
        }
        if (Model.getFacade().isAGeneralizableElement(node)) {
            Collection generalizations =
                Model.getFacade().getGeneralizations(node);

            for (Object generalization : generalizations) {
                if (canAddEdge((GraphEdge) generalization)) {
                    addEdge((GraphEdge) generalization);
                }
                return;
            }
            Collection specializations =
                Model.getFacade().getSpecializations(node);
            for (Object specialization : specializations) {
                if (canAddEdge((GraphEdge) specialization)) {
                    addEdge((GraphEdge) specialization);
                }
                return;
            }
        }
        if (Model.getFacade().isAModelElement(node)) {
            List dependencies =
                new ArrayList(Model.getFacade().getClientDependencies(node));
            dependencies.addAll(Model.getFacade().getSupplierDependencies(node));
            for (Object dependency : dependencies) {
                if (canAddEdge((GraphEdge) dependency)) {
                    addEdge((GraphEdge) dependency);
                }
                return;
            }
        }
    }


    /*
     * @see java.beans.VetoableChangeListener#vetoableChange(java.beans.PropertyChangeEvent)
     */
    public void vetoableChange(PropertyChangeEvent pce) {
        if ("ownedElement".equals(pce.getPropertyName())) {
            List oldOwned = (List) pce.getOldValue();
            Object eo = pce.getNewValue();
            Object me = Model.getFacade().getModelElement(eo);
            if (oldOwned.contains(eo)) {
                LOG.log(Level.FINE, "model removed {0}", me);
                if (Model.getFacade().isANode(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isANodeInstance(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isAComponent(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isAComponentInstance(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isAClass(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isAInterface(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isAObject(me)) {
                    removeNode((NetNode) me);
                }
                if (Model.getFacade().isAAssociation(me)) {
                    removeEdge((GraphEdge) me);
                }
                if (Model.getFacade().isADependency(me)) {
                    removeEdge((GraphEdge) me);
                }
                if (Model.getFacade().isALink(me)) {
                    removeEdge((GraphEdge) me);
                }
            } else {
                LOG.log(Level.FINE, "model added {0}", me);
            }
        }
    }

}
