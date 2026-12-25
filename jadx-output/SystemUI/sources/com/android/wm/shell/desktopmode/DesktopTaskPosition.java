package com.android.wm.shell.desktopmode;

import android.graphics.Point;
import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DesktopTaskPosition {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BottomLeft extends DesktopTaskPosition {
        public static final BottomLeft INSTANCE = new BottomLeft();

        private BottomLeft() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BottomLeft);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.left, rect.bottom - rect2.height());
        }

        public int hashCode() {
            return -1215550673;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return TopRight.INSTANCE;
        }

        public String toString() {
            return "BottomLeft";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BottomRight extends DesktopTaskPosition {
        public static final BottomRight INSTANCE = new BottomRight();

        private BottomRight() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BottomRight);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.right - rect2.width(), rect.bottom - rect2.height());
        }

        public int hashCode() {
            return 978295796;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return TopLeft.INSTANCE;
        }

        public String toString() {
            return "BottomRight";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Center extends DesktopTaskPosition {
        public static final Center INSTANCE = new Center();

        private Center() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Center);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(((rect.width() - rect2.width()) / 2) + rect.left, (int) (((rect.height() - rect2.height()) * 0.375f) + rect.top));
        }

        public int hashCode() {
            return 2013400370;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return BottomRight.INSTANCE;
        }

        public String toString() {
            return "Center";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LeftSnapped extends DesktopTaskPosition {
        public static final LeftSnapped INSTANCE = new LeftSnapped();

        private LeftSnapped() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LeftSnapped);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.left, rect.top);
        }

        public int hashCode() {
            return -1644222399;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return Center.INSTANCE;
        }

        public String toString() {
            return "LeftSnapped";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Maximized extends DesktopTaskPosition {
        public static final Maximized INSTANCE = new Maximized();

        private Maximized() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Maximized);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.left, rect.top);
        }

        public int hashCode() {
            return -1601393381;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return Center.INSTANCE;
        }

        public String toString() {
            return "Maximized";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RightSnapped extends DesktopTaskPosition {
        public static final RightSnapped INSTANCE = new RightSnapped();

        private RightSnapped() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RightSnapped);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.right - rect2.width(), rect.top);
        }

        public int hashCode() {
            return -1982784922;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return Center.INSTANCE;
        }

        public String toString() {
            return "RightSnapped";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopLeft extends DesktopTaskPosition {
        public static final TopLeft INSTANCE = new TopLeft();

        private TopLeft() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TopLeft);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.left, rect.top);
        }

        public int hashCode() {
            return 480509375;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return BottomLeft.INSTANCE;
        }

        public String toString() {
            return "TopLeft";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopRight extends DesktopTaskPosition {
        public static final TopRight INSTANCE = new TopRight();

        private TopRight() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TopRight);
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public Point getTopLeftCoordinates(Rect rect, Rect rect2) {
            return new Point(rect.right - rect2.width(), rect.top);
        }

        public int hashCode() {
            return 2016549732;
        }

        @Override // com.android.wm.shell.desktopmode.DesktopTaskPosition
        public DesktopTaskPosition next() {
            return Center.INSTANCE;
        }

        public String toString() {
            return "TopRight";
        }
    }

    public /* synthetic */ DesktopTaskPosition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Point getTopLeftCoordinates(Rect rect, Rect rect2);

    public abstract DesktopTaskPosition next();

    private DesktopTaskPosition() {
    }
}
