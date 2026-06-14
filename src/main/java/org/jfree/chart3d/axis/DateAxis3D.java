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

import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.awt.font.LineMetrics;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.jfree.chart3d.Chart3DHints;
import org.jfree.chart3d.data.Range;
import org.jfree.chart3d.graphics2d.TextAnchor;
import org.jfree.chart3d.graphics3d.RenderedElement;
import org.jfree.chart3d.graphics3d.RenderingInfo;
import org.jfree.chart3d.graphics3d.internal.Utils2D;
import org.jfree.chart3d.interaction.InteractiveElementType;
import org.jfree.chart3d.internal.Args;
import org.jfree.chart3d.internal.ObjectUtils;
import org.jfree.chart3d.internal.TextUtils;
import org.jfree.chart3d.plot.CategoryPlot3D;
import org.jfree.chart3d.plot.XYZPlot;

/**
 * A date/time axis for use with 3D plots. Instances of this class can be
 * used as the X, Y or Z axes in an {@link XYZPlot}.
 * <br><br>
 * NOTE: This class is serializable, but the serialization format is subject 
 * to change in future releases and should not be relied upon for persisting 
 * instances of this class. 
 */
@SuppressWarnings("serial")
public class DateAxis3D extends AbstractValueAxis3D implements ValueAxis3D,
        Serializable {

    private static final DateFormat DEFAULT_DATE_FORMAT 
            = new SimpleDateFormat("yyyy-MM-dd");

    private static final long MILLISECOND = 1L;
    private static final long SECOND = 1000L * MILLISECOND;
    private static final long MINUTE = 60L * SECOND;
    private static final long HOUR = 60L * MINUTE;
    private static final long DAY = 24L * HOUR;
    private static final long WEEK = 7L * DAY;
    private static final long MONTH = 30L * DAY;
    private static final long YEAR = 365L * DAY;

    private static final long[] STANDARD_TICK_SIZES = {
        1L * SECOND, 5L * SECOND, 10L * SECOND, 30L * SECOND,
        1L * MINUTE, 5L * MINUTE, 10L * MINUTE, 30L * MINUTE,
        1L * HOUR, 2L * HOUR, 6L * HOUR, 12L * HOUR,
        1L * DAY, 2L * DAY, 7L * DAY, 14L * DAY,
        1L * MONTH, 2L * MONTH, 3L * MONTH, 6L * MONTH,
        1L * YEAR, 2L * YEAR, 5L * YEAR, 10L * YEAR
    };

    private static final DateFormat[] STANDARD_DATE_FORMATS = {
        new SimpleDateFormat("HH:mm:ss.SSS"),
        new SimpleDateFormat("HH:mm:ss"),
        new SimpleDateFormat("HH:mm:ss"),
        new SimpleDateFormat("HH:mm:ss"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("HH:mm"),
        new SimpleDateFormat("MM-dd HH:mm"),
        new SimpleDateFormat("yyyy-MM-dd"),
        new SimpleDateFormat("yyyy-MM-dd"),
        new SimpleDateFormat("yyyy-MM-dd"),
        new SimpleDateFormat("yyyy-MM-dd"),
        new SimpleDateFormat("yyyy-MM"),
        new SimpleDateFormat("yyyy-MM"),
        new SimpleDateFormat("yyyy-MM"),
        new SimpleDateFormat("yyyy-MM"),
        new SimpleDateFormat("yyyy"),
        new SimpleDateFormat("yyyy"),
        new SimpleDateFormat("yyyy"),
        new SimpleDateFormat("yyyy")
    };

    private TimeZone timeZone;
    
    private DateFormat dateFormat;
    
    private long tickSize;

    /**
     * Creates a new date axis with the specified label.
     * 
     * @param label  the axis label ({@code null} permitted).
     */
    public DateAxis3D(String label) {
        this(label, new Range(0.0, 1.0));
    }
    
    /**
     * Creates a new date axis with the specified label and range.
     * 
     * @param label  the axis label ({@code null} permitted).
     * @param range  the range ({@code null} not permitted).
     */
    public DateAxis3D(String label, Range range) {
        super(label, range);
        this.timeZone = TimeZone.getDefault();
        this.dateFormat = DEFAULT_DATE_FORMAT;
        this.tickSize = DAY;
    }
    
    /**
     * Creates a new date axis with the specified label and date range.
     * 
     * @param label  the axis label ({@code null} permitted).
     * @param lower  the lower bound date.
     * @param upper  the upper bound date.
     */
    public DateAxis3D(String label, Date lower, Date upper) {
        this(label, new Range(lower.getTime(), upper.getTime()));
    }
    
    /**
     * Returns the time zone for the axis.
     * 
     * @return The time zone (never {@code null}).
     */
    public TimeZone getTimeZone() {
        return this.timeZone;
    }
    
    /**
     * Sets the time zone for the axis.
     * 
     * @param timeZone  the time zone ({@code null} not permitted).
     */
    public void setTimeZone(TimeZone timeZone) {
        Args.nullNotPermitted(timeZone, "timeZone");
        this.timeZone = timeZone;
        fireChangeEvent(false);
    }
    
    /**
     * Returns the date format used for tick labels.
     * 
     * @return The date format (never {@code null}).
     */
    public DateFormat getDateFormat() {
        return this.dateFormat;
    }
    
    /**
     * Sets the date format used for tick labels.
     * 
     * @param format  the date format ({@code null} not permitted).
     */
    public void setDateFormat(DateFormat format) {
        Args.nullNotPermitted(format, "format");
        this.dateFormat = format;
        fireChangeEvent(false);
    }
    
    /**
     * Sets the axis range using dates.
     * 
     * @param lower  the lower bound.
     * @param upper  the upper bound.
     */
    public void setDateRange(Date lower, Date upper) {
        setRange(lower.getTime(), upper.getTime());
    }
    
    /**
     * Returns the lower bound of the axis range as a date.
     * 
     * @return The lower bound date.
     */
    public Date getLowerDate() {
        return new Date((long) getRange().getMin());
    }
    
    /**
     * Returns the upper bound of the axis range as a date.
     * 
     * @return The upper bound date.
     */
    public Date getUpperDate() {
        return new Date((long) getRange().getMax());
    }

    @Override
    protected Range adjustedDataRange(Range range) {
        Args.nullNotPermitted(range, "range");
        double lm = range.getLength() * getLowerMargin();
        double um = range.getLength() * getUpperMargin();
        double lowerBound = range.getMin() - lm;
        double upperBound = range.getMax() + um;
        if ((upperBound - lowerBound) < getMinAutoRangeLength()) {
            double adj = (getMinAutoRangeLength() - (upperBound - lowerBound)) / 2.0;
            lowerBound -= adj;
            upperBound += adj;
        }
        return new Range(lowerBound, upperBound);
    }
    
    /**
     * Draws the axis to the supplied graphics target.
     *
     * @param g2  the graphics target ({@code null} not permitted).
     * @param pt0  the starting point ({@code null} not permitted).
     * @param pt1  the ending point ({@code null} not permitted).
     * @param opposingPt  an opposing point.
     * @param tickData  tick details ({@code null} not permitted).
     * @param info  an object to be populated with rendering info.
     * @param hinting  perform element hinting?
     */
    @Override
    public void draw(Graphics2D g2, Point2D pt0, Point2D pt1, 
            Point2D opposingPt, List<TickData> tickData, RenderingInfo info,
            boolean hinting) {
        
        if (!isVisible()) {
            return;
        }
        if (pt0.equals(pt1)) {
            return;
        }
        
        g2.setStroke(getLineStroke());
        g2.setPaint(getLineColor());
        Line2D axisLine = new Line2D.Float(pt0, pt1);  
        g2.draw(axisLine);
        
        g2.setFont(getTickLabelFont());
        double maxTickLabelDim = 0.0;
        if (getTickLabelOrientation().equals(LabelOrientation.PARALLEL)) {
            LineMetrics lm = g2.getFontMetrics().getLineMetrics("123", g2);
            maxTickLabelDim = lm.getHeight();
        }
        double tickMarkLength = getTickMarkLength();
        double tickLabelOffset = getTickLabelOffset();
        g2.setPaint(getTickMarkPaint());
        g2.setStroke(getTickMarkStroke());
        for (TickData t : tickData) {
            if (tickMarkLength > 0.0) {
                Line2D tickLine = Utils2D.createPerpendicularLine(axisLine, 
                       t.getAnchorPt(), tickMarkLength, opposingPt);
                g2.draw(tickLine);
            }
            String tickLabel = this.dateFormat.format(new Date((long) t.getDataValue()));
            if (getTickLabelOrientation().equals(LabelOrientation.PERPENDICULAR)) {
                maxTickLabelDim = Math.max(maxTickLabelDim, 
                        g2.getFontMetrics().stringWidth(tickLabel));
            }
        }
            
        if (getTickLabelsVisible()) {
            g2.setPaint(getTickLabelColor());
            if (getTickLabelOrientation().equals(LabelOrientation.PERPENDICULAR)) {
                drawPerpendicularTickLabels(g2, axisLine, opposingPt, tickData,
                        info, hinting);
            } else {
                drawParallelTickLabels(g2, axisLine, opposingPt, tickData, 
                        info, hinting);
            }
        } else {
            maxTickLabelDim = 0.0;
        }

        if (getLabel() != null) {
            drawAxisLabel(getLabel(), g2, axisLine, opposingPt, 
                    maxTickLabelDim + tickMarkLength + tickLabelOffset 
                    + getLabelOffset(), info, hinting);
        }
    }
    
    private void drawParallelTickLabels(Graphics2D g2, Line2D axisLine,
            Point2D opposingPt, List<TickData> tickData, RenderingInfo info,
            boolean hinting) {
        
        g2.setFont(getTickLabelFont());
        double halfAscent = g2.getFontMetrics().getAscent() / 2.0;
        for (TickData t : tickData) {
            Line2D perpLine = Utils2D.createPerpendicularLine(axisLine, 
                    t.getAnchorPt(), getTickMarkLength()
                    + getTickLabelOffset() + halfAscent, opposingPt);
            double axisTheta = Utils2D.calculateTheta(axisLine);
            TextAnchor textAnchor = TextAnchor.CENTER;
            if (axisTheta >= Math.PI / 2.0) {
                axisTheta = axisTheta - Math.PI;
            } else if (axisTheta <= -Math.PI / 2) {
                axisTheta = axisTheta + Math.PI;  
            }
            String tickLabel = this.dateFormat.format(new Date((long) t.getDataValue()));
            if (hinting) {
                Map<String, String> m = new HashMap<>();
                m.put("ref", "{\"type\": \"valueTickLabel\", \"axis\": \"" 
                        + axisStr() + "\", \"value\": \"" 
                        + t.getDataValue() + "\"}");
                g2.setRenderingHint(Chart3DHints.KEY_BEGIN_ELEMENT, m);
            }
            Shape bounds = TextUtils.drawRotatedString(tickLabel, g2, 
                    (float) perpLine.getX2(), (float) perpLine.getY2(), 
                    textAnchor, axisTheta, textAnchor);
            if (hinting) {
                g2.setRenderingHint(Chart3DHints.KEY_END_ELEMENT, true);
            }
            if (info != null) {
                RenderedElement tickLabelElement = new RenderedElement(
                        InteractiveElementType.VALUE_AXIS_TICK_LABEL, bounds);
                tickLabelElement.setProperty("axis", axisStr());
                tickLabelElement.setProperty("value", t.getDataValue());
                info.addOffsetElement(tickLabelElement);
            }
        }
    }
    
    private void drawPerpendicularTickLabels(Graphics2D g2, Line2D axisLine,
            Point2D opposingPt, List<TickData> tickData, RenderingInfo info,
            boolean hinting) {
        for (TickData t : tickData) {
            double theta = Utils2D.calculateTheta(axisLine);
            double thetaAdj = theta + Math.PI / 2.0;
            if (thetaAdj < -Math.PI / 2.0) {
                thetaAdj = thetaAdj + Math.PI;
            }
            if (thetaAdj > Math.PI / 2.0) {
                thetaAdj = thetaAdj - Math.PI;
            }

            Line2D perpLine = Utils2D.createPerpendicularLine(axisLine, 
                    t.getAnchorPt(), getTickMarkLength() + getTickLabelOffset(), 
                    opposingPt);
            double perpTheta = Utils2D.calculateTheta(perpLine);  
            TextAnchor textAnchor = TextAnchor.CENTER_LEFT;
            if (Math.abs(perpTheta) > Math.PI / 2.0) {
                textAnchor = TextAnchor.CENTER_RIGHT;
            } 
            String tickLabel = this.dateFormat.format(new Date((long) t.getDataValue()));
            if (hinting) {
                Map<String, String> m = new HashMap<>();
                m.put("ref", "{\"type\": \"valueTickLabel\", \"axis\": \"" 
                        + axisStr() + "\", \"value\": \"" 
                        + t.getDataValue() + "\"}");
                g2.setRenderingHint(Chart3DHints.KEY_BEGIN_ELEMENT, m);
            }
            Shape bounds = TextUtils.drawRotatedString(tickLabel, g2, 
                    (float) perpLine.getX2(), (float) perpLine.getY2(), 
                    textAnchor, thetaAdj, textAnchor);
            if (hinting) {
                g2.setRenderingHint(Chart3DHints.KEY_END_ELEMENT, true);
            }
            if (info != null) {
                RenderedElement tickLabelElement = new RenderedElement(
                        InteractiveElementType.VALUE_AXIS_TICK_LABEL, bounds);
                tickLabelElement.setProperty("axis", axisStr());
                tickLabelElement.setProperty("value", t.getDataValue());
                info.addOffsetElement(tickLabelElement);
            }
        }   
    }
    
    @Override
    public double translateToWorld(double value, double length) {
        double p = getRange().percent(value, isInverted());
        return length * p;
    }
  
    @Override
    public double selectTick(Graphics2D g2, Point2D pt0, Point2D pt1, 
            Point2D opposingPt) {
        
        g2.setFont(getTickLabelFont()); 
        FontMetrics fm = g2.getFontMetrics(getTickLabelFont());        
        double length = pt0.distance(pt1);
        LabelOrientation orientation = getTickLabelOrientation();
        
        if (orientation.equals(LabelOrientation.PERPENDICULAR)) {
            double height = fm.getHeight();
            int maxTicks = (int) (length / (height * getTickLabelFactor()));
            if (maxTicks > 2) {
                double rangeLength = getRange().getLength();
                int idx = STANDARD_TICK_SIZES.length - 1;
                while (idx > 0 && rangeLength / STANDARD_TICK_SIZES[idx] < maxTicks) {
                    idx--;
                }
                if (idx < STANDARD_TICK_SIZES.length - 1) {
                    idx++;
                }
                this.tickSize = STANDARD_TICK_SIZES[idx];
                if (this.dateFormat == DEFAULT_DATE_FORMAT) {
                    this.dateFormat = STANDARD_DATE_FORMATS[idx];
                }
            } else {
                this.tickSize = (long) getRange().getLength();
            }
        } else {
            double rangeLength = getRange().getLength();
            int idx = STANDARD_TICK_SIZES.length - 1;
            boolean done = false;
            while (!done && idx > 0) {
                idx--;
                DateFormat f = STANDARD_DATE_FORMATS[idx];
                String s0 = f.format(new Date((long) getRange().getMin()));
                String s1 = f.format(new Date((long) getRange().getMax()));
                double w0 = fm.stringWidth(s0);
                double w1 = fm.stringWidth(s1);
                double w = Math.max(w0, w1);
                int n = (int) (length / (w * this.getTickLabelFactor()));
                if (n < rangeLength / STANDARD_TICK_SIZES[idx]) {
                    idx++;
                    done = true;
                }
            }
            this.tickSize = STANDARD_TICK_SIZES[idx];
            if (this.dateFormat == DEFAULT_DATE_FORMAT) {
                this.dateFormat = STANDARD_DATE_FORMATS[idx];
            }
        }
        return this.tickSize;
    }

    @Override
    public List<TickData> generateTickData(double tickUnit) {
        List<TickData> result = new ArrayList<>();
        if (Double.isNaN(tickUnit)) {
            result.add(new TickData(0, getRange().getMin()));
            result.add(new TickData(1, getRange().getMax()));
        } else {
            long tickUnitLong = (long) tickUnit;
            Calendar cal = Calendar.getInstance(this.timeZone);
            cal.setTimeInMillis((long) getRange().getMin());
            
            long firstTick = getFirstTick(cal, tickUnitLong);
            long x = firstTick;
            while (x <= getRange().getMax()) {
                result.add(new TickData(this.range.percent(x, isInverted()), x));
                x = nextTick(x, tickUnitLong);
            }
        }
        return result;
    }
    
    private long getFirstTick(Calendar cal, long tickUnit) {
        long time = cal.getTimeInMillis();
        if (tickUnit <= SECOND) {
            return (time / tickUnit) * tickUnit;
        } else if (tickUnit <= MINUTE) {
            cal.set(Calendar.MILLISECOND, 0);
            cal.set(Calendar.SECOND, 0);
            return cal.getTimeInMillis();
        } else if (tickUnit <= HOUR) {
            cal.set(Calendar.MILLISECOND, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MINUTE, 0);
            return cal.getTimeInMillis();
        } else if (tickUnit <= DAY) {
            cal.set(Calendar.MILLISECOND, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            return cal.getTimeInMillis();
        } else if (tickUnit <= MONTH) {
            cal.set(Calendar.MILLISECOND, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            return cal.getTimeInMillis();
        } else {
            cal.set(Calendar.MILLISECOND, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            cal.set(Calendar.MONTH, 0);
            return cal.getTimeInMillis();
        }
    }
    
    private long nextTick(long current, long tickUnit) {
        if (tickUnit <= WEEK) {
            return current + tickUnit;
        }
        Calendar cal = Calendar.getInstance(this.timeZone);
        cal.setTimeInMillis(current);
        if (tickUnit == MONTH) {
            cal.add(Calendar.MONTH, 1);
        } else if (tickUnit == 2 * MONTH) {
            cal.add(Calendar.MONTH, 2);
        } else if (tickUnit == 3 * MONTH) {
            cal.add(Calendar.MONTH, 3);
        } else if (tickUnit == 6 * MONTH) {
            cal.add(Calendar.MONTH, 6);
        } else if (tickUnit == YEAR) {
            cal.add(Calendar.YEAR, 1);
        } else if (tickUnit == 2 * YEAR) {
            cal.add(Calendar.YEAR, 2);
        } else if (tickUnit == 5 * YEAR) {
            cal.add(Calendar.YEAR, 5);
        } else if (tickUnit == 10 * YEAR) {
            cal.add(Calendar.YEAR, 10);
        } else {
            return current + tickUnit;
        }
        return cal.getTimeInMillis();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DateAxis3D)) {
            return false;
        }
        DateAxis3D that = (DateAxis3D) obj;
        if (this.tickSize != that.tickSize) {
            return false;
        }
        if (!this.timeZone.equals(that.timeZone)) {
            return false;
        }
        if (!ObjectUtils.equals(this.dateFormat, that.dateFormat)) {
            return false;
        }
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 59 * hash + Long.hashCode(this.tickSize);
        hash = 59 * hash + this.timeZone.hashCode();
        hash = 59 * hash + ObjectUtils.hashCode(this.dateFormat);
        return hash;
    }
}
