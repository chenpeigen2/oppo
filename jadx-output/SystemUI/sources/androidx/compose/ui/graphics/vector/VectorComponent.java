package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VectorComponent extends VNode {
    private final DrawCache cacheDrawScope;
    private final Function1 drawVectorBlock;
    private final MutableState intrinsicColorFilter$delegate;
    private Function0 invalidateCallback;
    public boolean isDirty;
    private String name;
    public long previousDrawSize;
    private final GroupComponent root;
    public float rootScaleX;
    public float rootScaleY;
    private ColorFilter tintFilter;
    private final MutableState viewportSize$delegate;

    public VectorComponent(GroupComponent groupComponent) {
        this.root = groupComponent;
        groupComponent.setInvalidateListener$ui(new Function1() { // from class: androidx.compose.ui.graphics.vector.VectorComponent.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                VectorComponent.access$doInvalidate(VectorComponent.this);
                return Unit.INSTANCE;
            }
        });
        this.name = "";
        this.isDirty = true;
        this.cacheDrawScope = new DrawCache();
        this.invalidateCallback = new Function0() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.intrinsicColorFilter$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        Size.Companion companion = Size.Companion;
        this.viewportSize$delegate = SnapshotStateKt.mutableStateOf(Size.m2871boximpl(companion.m2879getZeroNHjbRc()), SnapshotStateKt.structuralEqualityPolicy());
        this.previousDrawSize = companion.m2878getUnspecifiedNHjbRc();
        this.rootScaleX = 1.0f;
        this.rootScaleY = 1.0f;
        this.drawVectorBlock = new Function1() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DrawScope drawScope = (DrawScope) obj;
                GroupComponent root = this.this$0.getRoot();
                VectorComponent vectorComponent = this.this$0;
                float f = vectorComponent.rootScaleX;
                float f2 = vectorComponent.rootScaleY;
                long jM2843getZeroF1C5BW0 = Offset.Companion.m2843getZeroF1C5BW0();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
                long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(f, f2, jM2843getZeroF1C5BW0);
                    root.draw(drawScope);
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                    throw th;
                }
            }
        };
    }

    public static final void access$doInvalidate(VectorComponent vectorComponent) {
        vectorComponent.isDirty = true;
        vectorComponent.invalidateCallback.invoke();
    }

    public final void draw(DrawScope drawScope, float f, ColorFilter colorFilter) {
        ColorFilter colorFilterM3036tintxETnrds;
        DrawScope drawScope2;
        GroupComponent groupComponent = this.root;
        int iM3079getAlpha8_sVssgQ = (groupComponent.isTintable && groupComponent.m3320getTintColor0d7_KjU() != 16 && VectorKt.tintableWithAlphaMask(getIntrinsicColorFilter$ui()) && VectorKt.tintableWithAlphaMask(colorFilter)) ? ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ() : ImageBitmapConfig.Companion.m3080getArgb8888_sVssgQ();
        if (!this.isDirty && Size.m2872equalsimpl0(this.previousDrawSize, drawScope.mo3230getSizeNHjbRc()) && iM3079getAlpha8_sVssgQ == m3334getCacheBitmapConfig_sVssgQ$ui()) {
            drawScope2 = drawScope;
        } else {
            if (iM3079getAlpha8_sVssgQ == ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ()) {
                ColorFilter.Companion companion = ColorFilter.Companion;
                long jM3320getTintColor0d7_KjU = this.root.m3320getTintColor0d7_KjU();
                String str = VectorKt.DefaultGroupName;
                if (Color.m2998getAlphaimpl(jM3320getTintColor0d7_KjU) != 1.0f) {
                    jM3320getTintColor0d7_KjU = ColorKt.Color(Color.m3002getRedimpl(jM3320getTintColor0d7_KjU), Color.m3001getGreenimpl(jM3320getTintColor0d7_KjU), Color.m2999getBlueimpl(jM3320getTintColor0d7_KjU), 1.0f, Color.m3000getColorSpaceimpl(jM3320getTintColor0d7_KjU));
                }
                colorFilterM3036tintxETnrds = companion.m3036tintxETnrds(jM3320getTintColor0d7_KjU, BlendMode.Companion.m2964getSrcIn0nO6VwU());
            } else {
                colorFilterM3036tintxETnrds = null;
            }
            this.tintFilter = colorFilterM3036tintxETnrds;
            this.rootScaleX = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) / Float.intBitsToFloat((int) (m3335getViewportSizeNHjbRc$ui() >> 32));
            this.rootScaleY = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) / Float.intBitsToFloat((int) (m3335getViewportSizeNHjbRc$ui() & 4294967295L));
            drawScope2 = drawScope;
            this.cacheDrawScope.m3319drawCachedImageFqjB98A(iM3079getAlpha8_sVssgQ, (((int) Math.ceil(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)))) & 4294967295L) | (((int) Math.ceil(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)))) << 32), drawScope2, drawScope.getLayoutDirection(), this.drawVectorBlock);
            this.isDirty = false;
            this.previousDrawSize = drawScope2.mo3230getSizeNHjbRc();
        }
        if (colorFilter == null) {
            colorFilter = getIntrinsicColorFilter$ui() != null ? getIntrinsicColorFilter$ui() : this.tintFilter;
        }
        this.cacheDrawScope.drawInto(drawScope2, f, colorFilter);
    }

    /* renamed from: getCacheBitmapConfig-_sVssgQ$ui, reason: not valid java name */
    public final int m3334getCacheBitmapConfig_sVssgQ$ui() {
        ImageBitmap mCachedImage = this.cacheDrawScope.getMCachedImage();
        return mCachedImage != null ? mCachedImage.mo2900getConfig_sVssgQ() : ImageBitmapConfig.Companion.m3080getArgb8888_sVssgQ();
    }

    public final ColorFilter getIntrinsicColorFilter$ui() {
        return (ColorFilter) this.intrinsicColorFilter$delegate.getValue();
    }

    public final Function0 getInvalidateCallback$ui() {
        return this.invalidateCallback;
    }

    public final String getName() {
        return this.name;
    }

    public final GroupComponent getRoot() {
        return this.root;
    }

    /* renamed from: getViewportSize-NH-jbRc$ui, reason: not valid java name */
    public final long m3335getViewportSizeNHjbRc$ui() {
        return ((Size) this.viewportSize$delegate.getValue()).packedValue;
    }

    public final void setIntrinsicColorFilter$ui(ColorFilter colorFilter) {
        this.intrinsicColorFilter$delegate.setValue(colorFilter);
    }

    public final void setInvalidateCallback$ui(Function0 function0) {
        this.invalidateCallback = function0;
    }

    public final void setName(String str) {
        this.name = str;
    }

    /* renamed from: setViewportSize-uvyYCjk$ui, reason: not valid java name */
    public final void m3336setViewportSizeuvyYCjk$ui(long j) {
        this.viewportSize$delegate.setValue(Size.m2871boximpl(j));
    }

    public String toString() {
        return "Params: \tname: " + this.name + "\n\tviewportWidth: " + Float.intBitsToFloat((int) (m3335getViewportSizeNHjbRc$ui() >> 32)) + "\n\tviewportHeight: " + Float.intBitsToFloat((int) (m3335getViewportSizeNHjbRc$ui() & 4294967295L)) + OplusKeyguardSimInputViewController.LINE_BREAKS;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public void draw(DrawScope drawScope) {
        draw(drawScope, 1.0f, null);
    }
}
