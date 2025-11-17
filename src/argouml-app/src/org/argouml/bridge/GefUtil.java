package org.argouml.bridge;
/* *****************************************************************************
 * Copyright (c) 2025 Contributors - see below
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    rwellman
 *****************************************************************************
 */

import org.tigris.gef.presentation.Fig;
import org.tigris.gef.util.Localizer;

/**
 * An attempt to move all GEF code to this one class.
 * 
 * @author rwellman
 *
 */
public class GefUtil {

    /**
     * Converts a selected element to a target that is appropriate for a checklist.
     * <p>
     * The argument can be either a Fig, if a Figure when something is selected 
     * from a diagram or a model element when an object is selected from the explorer.
     * <p>
     * Used in: TabChecklist
     * <p>
     * @param t that is an object.
     * @return target that is always model element.
     */
    public static Object findTarget(Object t) {
        if (t instanceof Fig) {
            Fig f = (Fig) t;
            t = f.getOwner();
        }
        return t;
    }

    /**
     * Not sure yet exactly why this is necessary but taken from Main.java
     * 
     * @param directory
     */
    public static void setLastDirectory(String directory) {
        org.tigris.gef.base.Globals.setLastDirectory(directory);
    }

    /**
     * Not sure yet exactly why this is necessary but taken from Argo.java
     * 
     * @return
     */
    public static String getLastDirectory() {
        return org.tigris.gef.base.Globals.getLastDirectory();
    }

    /**
     * 
     * @param binding
     * @param resourceName
     */
    public static void addResource(String binding, String resourceName) {
        Localizer.addResource(binding, resourceName);
    }

    /**
     * 
     * @param binding
     * @param key
     * @return
     */
    public static String localize(String binding, String key) {
        return Localizer.localize(binding, key);
    }

}
