/* $Id$
 *****************************************************************************
 * Copyright (c) 2009-2012 Contributors - see below
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Bob Tarling
 *****************************************************************************
 *
 * Some portions of this file was previously release using the BSD License:
 */

package org.argouml.activity2.diagram;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import org.argouml.uml.diagram.UMLMutableGraphSupport;
import org.tigris.gef.graph.GraphEdge;
import org.tigris.gef.graph.presentation.NetNode;
import org.tigris.gef.graph.presentation.NetPort;

/**
 * 
 *
 */
class ActivityDiagramGraphModel extends UMLMutableGraphSupport {

    @SuppressWarnings("unused")
    private static final Logger LOG = Logger.getLogger(ActivityDiagramGraphModel.class.getName());

    private static final long serialVersionUID = 1L;

    ActivityDiagramGraphModel() {
        super();
    }

    /*
     * @see org.tigris.gef.graph.GraphModel#getPorts(java.lang.Object)
     */
    @Override
    public List<NetPort> getPorts(Object nodeOrEdge) {
        List<NetPort> res = new ArrayList<>();
        return res;
    }

    @Override
    public List<GraphEdge> getInEdges(NetPort port) {
        // TODO: Auto-generated method stub
        return null;
    }

    @Override
    public List<GraphEdge> getOutEdges(NetPort port) {
        // TODO: Auto-generated method stub
        return null;
    }

    @Override
    public NetNode getOwner(NetPort port) {
        return port.getParentNode(); // 0.14 need to test this because it used to return the port object itself
    }

    @Override
    public void changeConnectedNode(NetNode newNode, NetNode oldNode, GraphEdge edge, boolean isSource) {
        // TODO Auto-generated method stub
        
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

}
