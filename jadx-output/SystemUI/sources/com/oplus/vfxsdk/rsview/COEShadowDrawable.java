package com.oplus.vfxsdk.rsview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import com.oplus.effectengine.blur.BlurConstantsKt;
import com.oplus.vfxsdk.common.AbsAnimator;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.common.IAnimator;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class COEShadowDrawable extends Drawable implements IAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "COE:ShadowDrawable";
    public AbsAnimator animator;
    private final FpsControl fpsControl;
    private final COEShadowDrawable$frameCallback$1 frameCallback;
    public boolean mIsProjected;
    public int mOpacity;
    private final Paint mPaint;
    private RectF mRect;
    private RectF mResolution;
    public int offsetx;
    public int offsety;
    private View.OnAttachStateChangeListener onAttachStateChangeListener;
    private StatusType runingStatus;
    private Utils utils;
    private WeakReference<View> weakHostView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusType[] $VALUES;
        public static final StatusType RUNNING;
        public static final StatusType STOP;
        private final int value;

        static {
            StatusType statusType = new StatusType("STOP", 0, 0);
            STOP = statusType;
            StatusType statusType2 = new StatusType("RUNNING", 1, 1);
            RUNNING = statusType2;
            StatusType[] statusTypeArr = {statusType, statusType2, new StatusType("PAUSE", 2, 2)};
            $VALUES = statusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusTypeArr);
        }

        public StatusType(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static StatusType valueOf(String str) {
            return (StatusType) Enum.valueOf(StatusType.class, str);
        }

        public static StatusType[] values() {
            return (StatusType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.vfxsdk.rsview.COEShadowDrawable$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ COEShadowDrawable this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Log.i(Utils.TAG, "COE:ShadowDrawable=>Host onViewAttachedToWindow");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Log.i(Utils.TAG, "COE:ShadowDrawable=>Host onViewDetachedFromWindow");
            this.this$0.stop();
        }
    }

    public COEShadowDrawable(Context context, String str, boolean z, RuntimeShaderOptions runtimeShaderOptions) throws IOException {
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mRect = new RectF();
        this.mResolution = new RectF();
        this.mOpacity = -3;
        this.mIsProjected = true;
        this.utils = new Utils();
        this.runingStatus = StatusType.STOP;
        this.fpsControl = new FpsControl();
        Log.i(Utils.TAG, "COE:ShadowDrawable=>construct shadowDrawable");
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            COEParse cOEParse = new COEParse();
            inputStreamOpen.getClass();
            setAnimator(new AnimatorEffectShader(cOEParse.parse(ByteStreamsKt.readBytes(inputStreamOpen), z), 0, runtimeShaderOptions));
            inputStreamOpen.close();
            CloseableKt.closeFinally(inputStreamOpen, null);
            paint.setShader(((AnimatorEffectShader) getAnimator()).getShader());
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_OVER;
            paint.setXfermode(new PorterDuffXfermode(mode));
            if (runtimeShaderOptions.getEnableBlend()) {
                paint.setXfermode(new PorterDuffXfermode(((RuntimeShaderAnimator) getAnimator()).getPorterDuffMode(0)));
            } else {
                paint.setXfermode(new PorterDuffXfermode(mode));
            }
            this.utils = new Utils();
            COEShadowDrawable$frameCallback$1 cOEShadowDrawable$frameCallback$1 = new COEShadowDrawable$frameCallback$1();
            cOEShadowDrawable$frameCallback$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.frameCallback = cOEShadowDrawable$frameCallback$1;
        } finally {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        double dRefreshTimestamp = this.utils.refreshTimestamp(System.currentTimeMillis() / 1000.0d);
        RuntimeShader shader = getShader();
        if (shader != null) {
            shader.setFloatUniform("u_time", (float) dRefreshTimestamp);
        }
        RuntimeShader shader2 = getShader();
        if (shader2 != null) {
            shader2.setFloatUniform(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, new float[]{this.mResolution.width(), this.mResolution.height()});
        }
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, this.offsetx * (-1.0f), this.offsety * (-1.0f), 1.0f};
        RuntimeShader shader3 = getShader();
        if (shader3 != null) {
            shader3.setFloatUniform("u_matResolution", fArr);
        }
        ((AnimatorEffectShader) getAnimator()).update();
        canvas.drawRect(this.mResolution, this.mPaint);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public HashMap<String, PassParams[]> getAllTrigers() {
        return IAnimator.DefaultImpls.getAllTrigers(this);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public AbsAnimator getAnimator() {
        AbsAnimator absAnimator = this.animator;
        if (absAnimator != null) {
            return absAnimator;
        }
        return null;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public HashMap<String, Animator> getAnimators() {
        return IAnimator.DefaultImpls.getAnimators(this);
    }

    public final boolean getMIsProjected() {
        return this.mIsProjected;
    }

    public final int getMOpacity() {
        return this.mOpacity;
    }

    public final Paint getMPaint() {
        return this.mPaint;
    }

    public final RectF getMRect() {
        return this.mRect;
    }

    public final RectF getMResolution() {
        return this.mResolution;
    }

    public final int getOffsetx() {
        return this.offsetx;
    }

    public final int getOffsety() {
        return this.offsety;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        Log.i(Utils.TAG, "COE:ShadowDrawable=>getOpacity: " + this.mOpacity);
        return this.mOpacity;
    }

    public final Paint getPaint() {
        return this.mPaint;
    }

    public final StatusType getRunningStatus() {
        return this.runingStatus;
    }

    public final RuntimeShader getShader() {
        return ((AnimatorEffectShader) getAnimator()).getShader();
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public PassParams[] getTriger(String str) {
        return IAnimator.DefaultImpls.getTriger(this, str);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.mIsProjected;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Log.i(Utils.TAG, "COE:ShadowDrawable=>bounds:" + rect.width() + ", " + rect.height());
        this.mRect.set(rect);
        refreshResolution();
        RuntimeShader shader = getShader();
        if (shader != null) {
            shader.setFloatUniform(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, new float[]{this.mResolution.width(), this.mResolution.height()});
        }
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void onTriger(String str, boolean z, Function0 function0) {
        IAnimator.DefaultImpls.onTriger(this, str, z, function0);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void pauseAnim(String str) {
        IAnimator.DefaultImpls.pauseAnim(this, str);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void playAnim(String str) {
        IAnimator.DefaultImpls.playAnim(this, str);
    }

    public void playAnimTo(String str, float f) {
        IAnimator.DefaultImpls.playAnimTo(this, str, f);
    }

    public final void refreshResolution() {
        RectF rectF = this.mResolution;
        RectF rectF2 = this.mRect;
        float f = rectF2.left;
        int i = this.offsetx;
        rectF.left = f + i;
        float f2 = rectF2.top;
        int i2 = this.offsety;
        rectF.top = f2 + i2;
        rectF.right = rectF2.right - i;
        rectF.bottom = rectF2.bottom - i2;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void restartAnim(String str) {
        IAnimator.DefaultImpls.restartAnim(this, str);
    }

    public void seekAnimNext(String str) {
        IAnimator.DefaultImpls.seekAnimNext(this, str);
    }

    public void seekAnimTo(String str, float f) {
        IAnimator.DefaultImpls.seekAnimTo(this, str, f);
    }

    public void seekAnimToEnd(String str) {
        IAnimator.DefaultImpls.seekAnimToEnd(this, str);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Log.i(Utils.TAG, "COE:ShadowDrawable=>setAlpha: " + i);
        this.mPaint.setAlpha(i);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimEndListener(String str, Function0 function0) {
        IAnimator.DefaultImpls.setAnimEndListener(this, str, function0);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimMode(String str, Animator.AnimMode animMode) {
        IAnimator.DefaultImpls.setAnimMode(this, str, animMode);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimUpdateListener(String str, Function1 function1) {
        IAnimator.DefaultImpls.setAnimUpdateListener(this, str, function1);
    }

    public void setAnimator(AbsAnimator absAnimator) {
        this.animator = absAnimator;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimatorEndCb(Function0 function0) {
        IAnimator.DefaultImpls.setAnimatorEndCb(this, function0);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimatorStartCb(Function0 function0) {
        IAnimator.DefaultImpls.setAnimatorStartCb(this, function0);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Log.i(Utils.TAG, "COE:ShadowDrawable=>setColorFilter: " + colorFilter);
        this.mPaint.setColorFilter(colorFilter);
    }

    public final void setFPS(Integer num) {
        this.fpsControl.setFPS(num);
    }

    public final void setMIsProjected(boolean z) {
        this.mIsProjected = z;
    }

    public final void setMOpacity(int i) {
        this.mOpacity = i;
    }

    public final void setMRect(RectF rectF) {
        this.mRect = rectF;
    }

    public final void setMResolution(RectF rectF) {
        this.mResolution = rectF;
    }

    public final COEShadowDrawable setOffset(int i, int i2) {
        this.offsetx = i;
        this.offsety = i2;
        refreshResolution();
        return this;
    }

    public final void setOffsetx(int i) {
        this.offsetx = i;
    }

    public final void setOffsety(int i) {
        this.offsety = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(String str, T... tArr) {
        AnimatorEffectShader animatorEffectShader = (AnimatorEffectShader) getAnimator();
        str.getClass();
        animatorEffectShader.setParameter(str, Arrays.copyOf(tArr, tArr.length));
    }

    public final void setProjected(boolean z) {
        View view;
        if (this.mIsProjected != z) {
            this.mIsProjected = z;
            WeakReference<View> weakReference = this.weakHostView;
            if (weakReference == null || (view = weakReference.get()) == null) {
                return;
            }
            view.invalidate();
        }
    }

    public final COEShadowDrawable start(View view) {
        Log.i(Utils.TAG, "COE:ShadowDrawable=>start");
        if (this.runingStatus != StatusType.STOP) {
            return this;
        }
        this.runingStatus = StatusType.RUNNING;
        this.weakHostView = new WeakReference<>(view);
        if (view != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.onAttachStateChangeListener = anonymousClass1;
            view.addOnAttachStateChangeListener(anonymousClass1);
        }
        Choreographer.getInstance().postFrameCallback(this.frameCallback);
        return this;
    }

    public final COEShadowDrawable stop() {
        StatusType statusType = this.runingStatus;
        StatusType statusType2 = StatusType.STOP;
        if (statusType == statusType2) {
            return this;
        }
        this.runingStatus = statusType2;
        WeakReference<View> weakReference = this.weakHostView;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this.onAttachStateChangeListener);
        }
        this.weakHostView = null;
        return this;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void stopAnim(String str) {
        IAnimator.DefaultImpls.stopAnim(this, str);
    }
}
