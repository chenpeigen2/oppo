package androidx.core.view;

import android.graphics.Matrix;
import android.graphics.Path;
import android.view.DisplayShape;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.graphics.PathParser;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DisplayShapeCompat {
    public static final DisplayShapeCompat EMPTY = new DisplayShapeCompat("", 0, 0);
    public Impl mImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Impl {
        Path getPath();

        DisplayShape getPlatformDisplayShape();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Impl34 implements Impl {
        public DisplayShape mPlatformDisplayShape;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Impl34) {
                return this.mPlatformDisplayShape.equals(((Impl34) obj).mPlatformDisplayShape);
            }
            return false;
        }

        @Override // androidx.core.view.DisplayShapeCompat.Impl
        public Path getPath() {
            return this.mPlatformDisplayShape.getPath();
        }

        @Override // androidx.core.view.DisplayShapeCompat.Impl
        public DisplayShape getPlatformDisplayShape() {
            return this.mPlatformDisplayShape;
        }

        public final int hashCode() {
            return this.mPlatformDisplayShape.hashCode();
        }

        public final String toString() {
            return "DisplayShapeCompat{mPlatformDisplayShape=" + this.mPlatformDisplayShape + '}';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImplBase implements Impl {
        public Path mCachedPath;
        public int mDisplayHeight;
        public String mDisplayShapeSpec;
        public int mDisplayWidth;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImplBase)) {
                return false;
            }
            ImplBase implBase = (ImplBase) obj;
            return this.mDisplayShapeSpec.equals(implBase.mDisplayShapeSpec) && this.mDisplayWidth == implBase.mDisplayWidth && this.mDisplayHeight == implBase.mDisplayHeight;
        }

        @Override // androidx.core.view.DisplayShapeCompat.Impl
        public Path getPath() {
            String str = this.mDisplayShapeSpec;
            Path path = this.mCachedPath;
            if (path != null) {
                return path;
            }
            if (str.isEmpty()) {
                return new Path();
            }
            try {
                Path pathCreatePathFromPathData = PathParser.createPathFromPathData(str);
                if (!pathCreatePathFromPathData.isEmpty()) {
                    pathCreatePathFromPathData.transform(new Matrix());
                }
                this.mCachedPath = pathCreatePathFromPathData;
                return pathCreatePathFromPathData;
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Failed to parse DisplayShapeCompat path data: ".concat(str), e);
            }
        }

        @Override // androidx.core.view.DisplayShapeCompat.Impl
        public DisplayShape getPlatformDisplayShape() {
            return null;
        }

        public final int hashCode() {
            String str = this.mDisplayShapeSpec;
            Integer numValueOf = Integer.valueOf(this.mDisplayWidth);
            Integer numValueOf2 = Integer.valueOf(this.mDisplayHeight);
            Float fValueOf = Float.valueOf(1.0f);
            return Objects.hash(str, numValueOf, numValueOf2, fValueOf, 0, 0, 0, fValueOf);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DisplayShapeCompat{ spec=");
            sb.append(Integer.valueOf(this.mDisplayShapeSpec.hashCode()));
            sb.append(" displayWidth=");
            sb.append(this.mDisplayWidth);
            sb.append(" displayHeight=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mDisplayHeight, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}", sb);
        }
    }

    public DisplayShapeCompat(String str, int i, int i2) {
        ImplBase implBase = new ImplBase();
        implBase.mDisplayShapeSpec = str;
        implBase.mDisplayWidth = i;
        implBase.mDisplayHeight = i2;
        VarHandle.storeStoreFence();
        this.mImpl = implBase;
    }

    public static DisplayShapeCompat create(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        String string;
        if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("M0,", i8, i7, " A", ",");
            RectList$$ExternalSyntheticOutline0.m(i8, i, " 0 1,1 ", ",", sbM);
            RectList$$ExternalSyntheticOutline0.m(i8, i7, " A", ",", sbM);
            string = TimerSpan$$ExternalSyntheticOutline0.m(i8, i8, " 0 1,1 0,", " Z", sbM);
        } else {
            StringBuilder sb = new StringBuilder("M ");
            int iMin = Math.min(i / 2, i2 / 2);
            int iMin2 = Math.min(iMin, i3);
            int iMin3 = Math.min(iMin, i4);
            int iMin4 = Math.min(iMin, i5);
            int iMin5 = Math.min(iMin, i6);
            sb.append(iMin2);
            sb.append(",0 L ");
            sb.append(i - iMin3);
            sb.append(",0");
            if (iMin3 > 0) {
                DisplayShapeCompat$$ExternalSyntheticOutline0.m(iMin3, iMin3, " A ", ",", sb);
                DisplayShapeCompat$$ExternalSyntheticOutline0.m(i, iMin3, " 0 0,1 ", ",", sb);
            }
            sb.append(" L ");
            sb.append(i);
            sb.append(",");
            sb.append(i2 - iMin4);
            if (iMin4 > 0) {
                DisplayShapeCompat$$ExternalSyntheticOutline0.m(iMin4, iMin4, " A ", ",", sb);
                sb.append(" 0 0,1 ");
                sb.append(i - iMin4);
                sb.append(",");
                sb.append(i2);
            }
            DisplayShapeCompat$$ExternalSyntheticOutline0.m(iMin5, i2, " L ", ",", sb);
            if (iMin5 > 0) {
                DisplayShapeCompat$$ExternalSyntheticOutline0.m(iMin5, iMin5, " A ", ",", sb);
                sb.append(" 0 0,1 0,");
                sb.append(i2 - iMin5);
            }
            if (iMin2 > 0) {
                DisplayShapeCompat$$ExternalSyntheticOutline0.m(iMin2, iMin2, " L 0,", " A ", sb);
                DisplayShapeCompat$$ExternalSyntheticOutline0.m(iMin2, iMin2, ",", " 0 0,1 ", sb);
                sb.append(",0");
            }
            sb.append(" Z");
            string = sb.toString();
        }
        return new DisplayShapeCompat(string, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DisplayShapeCompat) {
            return Objects.equals(this.mImpl, ((DisplayShapeCompat) obj).mImpl);
        }
        return false;
    }

    public Path getPath() {
        return this.mImpl.getPath();
    }

    public final int hashCode() {
        return Objects.hashCode(this.mImpl);
    }

    public final String toString() {
        return this.mImpl.toString();
    }
}
