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

package org.jfree.chart3d.axis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.jfree.chart3d.TestUtils;

import java.util.Date;
import java.util.TimeZone;
import org.jfree.chart3d.data.Range;

public class DateAxis3DTest {

    @Test
    public void testConstructorWithLabel() {
        DateAxis3D axis = new DateAxis3D("Date");
        assertEquals("Date", axis.getLabel());
        assertNotNull(axis.getRange());
    }

    @Test
    public void testConstructorWithLabelAndRange() {
        Date lower = new Date(1000000000L);
        Date upper = new Date(2000000000L);
        Range range = new Range(lower.getTime(), upper.getTime());
        DateAxis3D axis = new DateAxis3D("Date", range);
        assertEquals("Date", axis.getLabel());
        assertEquals(lower.getTime(), axis.getRange().getMin(), 0.0001);
        assertEquals(upper.getTime(), axis.getRange().getMax(), 0.0001);
    }

    @Test
    public void testConstructorWithLabelAndDates() {
        Date lower = new Date(1000000000L);
        Date upper = new Date(2000000000L);
        DateAxis3D axis = new DateAxis3D("Date", lower, upper);
        assertEquals("Date", axis.getLabel());
        assertEquals(lower.getTime(), axis.getRange().getMin(), 0.0001);
        assertEquals(upper.getTime(), axis.getRange().getMax(), 0.0001);
    }

    @Test
    public void testSetDateRange() {
        DateAxis3D axis = new DateAxis3D("Date");
        Date lower = new Date(1000000000L);
        Date upper = new Date(2000000000L);
        axis.setDateRange(lower, upper);
        assertEquals(lower.getTime(), axis.getRange().getMin(), 0.0001);
        assertEquals(upper.getTime(), axis.getRange().getMax(), 0.0001);
    }

    @Test
    public void testGetLowerDate() {
        Date lower = new Date(1000000000L);
        Date upper = new Date(2000000000L);
        DateAxis3D axis = new DateAxis3D("Date", lower, upper);
        assertEquals(lower, axis.getLowerDate());
    }

    @Test
    public void testGetUpperDate() {
        Date lower = new Date(1000000000L);
        Date upper = new Date(2000000000L);
        DateAxis3D axis = new DateAxis3D("Date", lower, upper);
        assertEquals(upper, axis.getUpperDate());
    }

    @Test
    public void testSetTimeZone() {
        DateAxis3D axis = new DateAxis3D("Date");
        TimeZone tz = TimeZone.getTimeZone("UTC");
        axis.setTimeZone(tz);
        assertEquals(tz, axis.getTimeZone());
    }

    @Test
    public void testTranslateToWorld() {
        Date lower = new Date(0L);
        Date upper = new Date(1000L);
        DateAxis3D axis = new DateAxis3D("Date", lower, upper);
        
        double length = 10.0;
        double midValue = 500.0;
        double midWorld = axis.translateToWorld(midValue, length);
        assertEquals(5.0, midWorld, 0.0001);
    }

    @Test
    public void testSerialization() {
        DateAxis3D axis1 = new DateAxis3D("Date");
        DateAxis3D axis2 = (DateAxis3D) TestUtils.serialized(axis1);
        assertEquals(axis1.getLabel(), axis2.getLabel());
        assertEquals(axis1.getRange(), axis2.getRange());
    }
}
