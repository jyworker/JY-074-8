/* ===========================================================
 * Orson Charts : a 3D chart library for the Java(tm) platform
 * ===========================================================
 * 
 * (C)opyright 2013-present, by David Gilbert.  All rights reserved.
 * 
 * https://github.com/jfree/orson-charts
 * 
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 * 
 * [Oracle and Java are registered trademarks of Oracle and/or its affiliates. 
 * Other names may be trademarks of their respective owners.]
 * 
 * If you do not wish to be bound by the terms of the GPL, an alternative
 * license is available to sponsors (higher tiers only) of the JFree projects.
 * For details, please see visit:
 *
 * https://github.com/sponsors/jfree
 * 
 */

package org.jfree.chart3d.renderer.gantt;

import java.awt.Color;
import org.jfree.chart3d.data.Range;
import org.jfree.chart3d.data.gantt.GanttDataset;
import org.jfree.chart3d.graphics3d.Dimension3D;
import org.jfree.chart3d.graphics3d.World;
import org.jfree.chart3d.plot.GanttPlot3D;
import org.jfree.chart3d.renderer.ComposeType;
import org.jfree.chart3d.renderer.Renderer3D;
import org.jfree.chart3d.renderer.Renderer3DChangeEvent;

/**
 * A renderer that can display data from a {@link GanttDataset} on a
 * {@link GanttPlot3D}.
 */
public interface GanttRenderer extends Renderer3D {

    /**
     * Returns the plot that this renderer is assigned to.
     * 
     * @return The plot (possibly {@code null}). 
     */
    GanttPlot3D getPlot();
  
    /**
     * Sets the plot that the renderer is assigned to.
     * 
     * @param plot  the plot ({@code null} permitted). 
     */
    void setPlot(GanttPlot3D plot);
    
    /**
     * Returns the color source for the renderer.
     * 
     * @return The color source (never {@code null}). 
     */
    GanttColorSource getColorSource();

    /**
     * Sets the color source for the renderer.
     * 
     * @param source  the color source ({@code null} not permitted).
     */
    void setColorSource(GanttColorSource source);

    /**
     * Sets the colors for the renderer.
     * 
     * @param colors  the colors. 
     */
    void setColors(Color... colors);

    /**
     * Returns the range that should be set on the x-axis (date axis).
     * 
     * @param dataset  the dataset ({@code null} not permitted).
     * 
     * @return The range (possibly {@code null}). 
     */
    Range findXRange(GanttDataset<?> dataset);
    
    /**
     * Returns the range that should be set on the y-axis (value axis).
     * 
     * @param dataset  the dataset ({@code null} not permitted).
     * 
     * @return The range. 
     */
    Range findYRange(GanttDataset<?> dataset);
    
    /**
     * Returns the range that should be set on the z-axis (category axis).
     * 
     * @param dataset  the dataset ({@code null} not permitted).
     * 
     * @return The range. 
     */
    Range findZRange(GanttDataset<?> dataset);

    /**
     * Returns the type of composition performed by the renderer.
     * 
     * @return The type of composition (never {@code null}).
     */
    ComposeType getComposeType();
    
    /**
     * Constructs and places one task from the specified dataset into the given 
     * world.
     * 
     * @param dataset the dataset ({@code null} not permitted).
     * @param resourceIndex  the resource index.
     * @param taskIndex  the task index.
     * @param world  the world ({@code null} not permitted).
     * @param dimensions  the dimensions ({@code null} not permitted).
     * @param xOffset  the x-offset.
     * @param yOffset  the y-offset.
     * @param zOffset  the z-offset.
     */
    void composeTask(GanttDataset<?> dataset, int resourceIndex, int taskIndex, 
            World world, Dimension3D dimensions, 
            double xOffset, double yOffset, double zOffset);

    /**
     * Composes all the 3D objects that this renderer needs to present.
     * 
     * @param plot  the plot.
     * @param world  the world ({@code null} not permitted).
     * @param dimensions  the dimensions ({@code null} not permitted).
     * @param xOffset  the x-offset.
     * @param yOffset  the y-offset.
     * @param zOffset  the z-offset.
     */
    void composeAll(GanttPlot3D plot, World world, Dimension3D dimensions, 
            double xOffset, double yOffset, double zOffset);
}
