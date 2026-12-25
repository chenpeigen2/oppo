package androidx.compose.ui.graphics.shadow;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidShadowContext implements PlatformShadowContext, DropShadowRendererProvider, InnerShadowRendererProvider {
    private MutableScatterMap dropShadowCache;
    private MutableScatterMap innerShadowCache;
    private ShadowKey shadowKey;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShadowKey {
        public float density;
        private LayoutDirection layoutDirection;
        private Shadow shadow;
        private Shape shape;
        public long size;

        public ShadowKey(Shape shape, long j, LayoutDirection layoutDirection, float f, Shadow shadow) {
            this.shape = shape;
            this.size = j;
            this.layoutDirection = layoutDirection;
            this.density = f;
            this.shadow = shadow;
        }

        /* renamed from: copy-eZhPAX0$default, reason: not valid java name */
        public static /* synthetic */ ShadowKey m3305copyeZhPAX0$default(ShadowKey shadowKey) {
            return shadowKey.m3306copyeZhPAX0(shadowKey.shape, shadowKey.size, shadowKey.layoutDirection, shadowKey.density, shadowKey.shadow);
        }

        public final Shape component1() {
            return this.shape;
        }

        public final LayoutDirection component3() {
            return this.layoutDirection;
        }

        public final Shadow component5() {
            return this.shadow;
        }

        /* renamed from: copy-eZhPAX0, reason: not valid java name */
        public final ShadowKey m3306copyeZhPAX0(Shape shape, long j, LayoutDirection layoutDirection, float f, Shadow shadow) {
            return new ShadowKey(shape, j, layoutDirection, f, shadow);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShadowKey)) {
                return false;
            }
            ShadowKey shadowKey = (ShadowKey) obj;
            return Intrinsics.areEqual(this.shape, shadowKey.shape) && Size.m2872equalsimpl0(this.size, shadowKey.size) && this.layoutDirection == shadowKey.layoutDirection && Float.compare(this.density, shadowKey.density) == 0 && Intrinsics.areEqual(this.shadow, shadowKey.shadow);
        }

        public final float getDensity() {
            return this.density;
        }

        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        public final Shadow getShadow() {
            return this.shadow;
        }

        public final Shape getShape() {
            return this.shape;
        }

        /* renamed from: getSize-NH-jbRc, reason: not valid java name */
        public final long m3307getSizeNHjbRc() {
            return this.size;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.density, (this.layoutDirection.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.shape.hashCode() * 31, 31, this.size)) * 31, 31);
            Shadow shadow = this.shadow;
            return iM + (shadow == null ? 0 : shadow.hashCode());
        }

        public final void setDensity(float f) {
            this.density = f;
        }

        public final void setLayoutDirection(LayoutDirection layoutDirection) {
            this.layoutDirection = layoutDirection;
        }

        public final void setShadow(Shadow shadow) {
            this.shadow = shadow;
        }

        public final void setShape(Shape shape) {
            this.shape = shape;
        }

        /* renamed from: setSize-uvyYCjk, reason: not valid java name */
        public final void m3308setSizeuvyYCjk(long j) {
            this.size = j;
        }

        public String toString() {
            return "ShadowKey(shape=" + this.shape + ", size=" + ((Object) Size.m2875toStringimpl(this.size)) + ", layoutDirection=" + this.layoutDirection + ", density=" + this.density + ", shadow=" + this.shadow + ')';
        }
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowContext
    public final void clearCache() {
        synchronized (this) {
            try {
                MutableScatterMap mutableScatterMap = this.dropShadowCache;
                if (mutableScatterMap != null) {
                    mutableScatterMap.clear();
                }
                MutableScatterMap mutableScatterMap2 = this.innerShadowCache;
                if (mutableScatterMap2 != null) {
                    mutableScatterMap2.clear();
                }
                this.shadowKey = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.graphics.shadow.PlatformShadowContext, androidx.compose.ui.graphics.shadow.ShadowContext
    public DropShadowPainter createDropShadowPainter(Shape shape, Shadow shadow) {
        return new DropShadowPainter(shape, shadow, this);
    }

    @Override // androidx.compose.ui.graphics.shadow.PlatformShadowContext, androidx.compose.ui.graphics.shadow.ShadowContext
    public InnerShadowPainter createInnerShadowPainter(Shape shape, Shadow shadow) {
        return new InnerShadowPainter(shape, shadow, this);
    }

    @Override // androidx.compose.ui.graphics.shadow.DropShadowRendererProvider
    /* renamed from: obtainDropShadowRenderer-eZhPAX0, reason: not valid java name */
    public DropShadowRenderer mo3303obtainDropShadowRenderereZhPAX0(Shape shape, long j, LayoutDirection layoutDirection, Density density, Shadow shadow) {
        DropShadowRenderer dropShadowRenderer;
        synchronized (this) {
            ShadowKey shadowKey = this.shadowKey;
            if (shadowKey == null) {
                ShadowKey shadowKey2 = new ShadowKey(RectangleShapeKt.getRectangleShape(), Size.Companion.m2879getZeroNHjbRc(), LayoutDirection.Ltr, 1.0f, null);
                this.shadowKey = shadowKey2;
                shadowKey = shadowKey2;
            }
            shadowKey.setShape(shape);
            shadowKey.m3308setSizeuvyYCjk(j);
            shadowKey.setLayoutDirection(layoutDirection);
            shadowKey.setDensity(density.getDensity());
            shadowKey.setShadow(shadow.copyWithoutOffset$ui_graphics());
            MutableScatterMap mutableScatterMap = this.dropShadowCache;
            if (mutableScatterMap == null) {
                mutableScatterMap = new MutableScatterMap();
                this.dropShadowCache = mutableScatterMap;
            }
            dropShadowRenderer = (DropShadowRenderer) mutableScatterMap.get(shadowKey);
            if (dropShadowRenderer == null) {
                dropShadowRenderer = new DropShadowRenderer(shadow, shape.mo170createOutlinePq9zytI(j, layoutDirection, density));
                MutableScatterMap mutableScatterMap2 = this.dropShadowCache;
                if (mutableScatterMap2 == null) {
                    mutableScatterMap2 = new MutableScatterMap();
                    this.dropShadowCache = mutableScatterMap2;
                }
                mutableScatterMap2.set(ShadowKey.m3305copyeZhPAX0$default(shadowKey), dropShadowRenderer);
            }
        }
        return dropShadowRenderer;
    }

    @Override // androidx.compose.ui.graphics.shadow.InnerShadowRendererProvider
    /* renamed from: obtainInnerShadowRenderer-eZhPAX0, reason: not valid java name */
    public InnerShadowRenderer mo3304obtainInnerShadowRenderereZhPAX0(Shape shape, long j, LayoutDirection layoutDirection, Density density, Shadow shadow) {
        InnerShadowRenderer innerShadowRenderer;
        synchronized (this) {
            ShadowKey shadowKey = this.shadowKey;
            if (shadowKey == null) {
                ShadowKey shadowKey2 = new ShadowKey(RectangleShapeKt.getRectangleShape(), Size.Companion.m2879getZeroNHjbRc(), LayoutDirection.Ltr, 1.0f, null);
                this.shadowKey = shadowKey2;
                shadowKey = shadowKey2;
            }
            shadowKey.setShape(shape);
            shadowKey.m3308setSizeuvyYCjk(j);
            shadowKey.setLayoutDirection(layoutDirection);
            shadowKey.setDensity(density.getDensity());
            shadowKey.setShadow(shadow);
            MutableScatterMap mutableScatterMap = this.innerShadowCache;
            if (mutableScatterMap == null) {
                mutableScatterMap = new MutableScatterMap();
                this.innerShadowCache = mutableScatterMap;
            }
            innerShadowRenderer = (InnerShadowRenderer) mutableScatterMap.get(shadowKey);
            if (innerShadowRenderer == null) {
                innerShadowRenderer = new InnerShadowRenderer(shadow, shape.mo170createOutlinePq9zytI(j, layoutDirection, density));
                MutableScatterMap mutableScatterMap2 = this.innerShadowCache;
                if (mutableScatterMap2 == null) {
                    mutableScatterMap2 = new MutableScatterMap();
                    this.innerShadowCache = mutableScatterMap2;
                }
                mutableScatterMap2.set(ShadowKey.m3305copyeZhPAX0$default(shadowKey), innerShadowRenderer);
            }
        }
        return innerShadowRenderer;
    }
}
