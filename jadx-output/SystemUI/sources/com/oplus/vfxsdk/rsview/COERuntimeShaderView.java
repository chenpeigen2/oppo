package com.oplus.vfxsdk.rsview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RuntimeShader;
import android.util.AttributeSet;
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
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class COERuntimeShaderView extends View implements IAnimator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "COERuntimeShader";
    public AbsAnimator animator;
    private final FpsControl fpsControl;
    private final COERuntimeShaderView$frameCallback$1 frameCallback;
    public boolean hasLoaded;
    private COERuntimeShaderListener listener;
    public boolean mFirstDrawed;
    public boolean playing;
    private final Paint shaderPaint;
    private Utils utils;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.oplus.vfxsdk.rsview.COERuntimeShaderView$frameCallback$1] */
    public COERuntimeShaderView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.shaderPaint = paint;
        this.utils = new Utils();
        this.fpsControl = new FpsControl();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.frameCallback = new Choreographer.FrameCallback() { // from class: com.oplus.vfxsdk.rsview.COERuntimeShaderView$frameCallback$1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                this.this$0.onDrawFrame(j);
                if (this.this$0.playing) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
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

    public final Paint getPaint() {
        return this.shaderPaint;
    }

    public final RuntimeShader getShader(int i) {
        return ((MultiPassShader) getAnimator()).getShader(i);
    }

    public final List<RuntimeShader> getShaders() {
        return ((MultiPassShader) getAnimator()).getShaders();
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public PassParams[] getTriger(String str) {
        return IAnimator.DefaultImpls.getTriger(this, str);
    }

    public final COERuntimeShaderView load(byte[] bArr, boolean z, boolean z2, RuntimeShaderOptions runtimeShaderOptions) {
        setAnimator(new MultiPassShader(new COEParse().parse(bArr, z), runtimeShaderOptions));
        Iterator<T> it = getShaders().iterator();
        while (it.hasNext()) {
            ((RuntimeShader) it.next()).setFloatUniform(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, getWidth(), getHeight());
        }
        this.shaderPaint.setShader(getShader());
        if (runtimeShaderOptions.getEnableBlend()) {
            this.shaderPaint.setXfermode(new PorterDuffXfermode(((RuntimeShaderAnimator) getAnimator()).getPorterDuffMode(0)));
        }
        if (z2) {
            start();
        }
        this.hasLoaded = true;
        return this;
    }

    public final COERuntimeShaderView loadFromStorage(String str, boolean z) {
        COERuntimeShaderView cOERuntimeShaderViewLoad;
        synchronized (this) {
            cOERuntimeShaderViewLoad = load(new FileInputStream(new File(str)), StringsKt__StringsJVMKt.endsWith(str, ".coz", false), z);
        }
        return cOERuntimeShaderViewLoad;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.i(Utils.TAG, "COERuntimeShader=>onDetachedFromWindow");
        if (this.playing) {
            this.playing = false;
        }
        Choreographer.getInstance().removeFrameCallback(this.frameCallback);
        if (this.hasLoaded) {
            HashMap<String, Animator> animators = getAnimators();
            if (animators != null) {
                Iterator<Map.Entry<String, Animator>> it = animators.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().stop();
                }
            }
            HashMap<String, Animator> animators2 = getAnimators();
            if (animators2 != null) {
                animators2.clear();
            }
        }
        this.shaderPaint.setShader(null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.hasLoaded) {
            canvas.drawPaint(this.shaderPaint);
        }
    }

    public final void onDrawFrame(long j) {
        Iterator<T> it = getShaders().iterator();
        while (it.hasNext()) {
            ((RuntimeShader) it.next()).setFloatUniform("u_time", (float) this.utils.refreshTimestamp(j / 1.0E9d));
        }
        ((MultiPassShader) getAnimator()).update();
        if (this.fpsControl.needInvalidate()) {
            updateRenderEffect();
            invalidate();
        }
        if (this.mFirstDrawed) {
            return;
        }
        this.mFirstDrawed = true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.hasLoaded) {
            Iterator<T> it = getShaders().iterator();
            while (it.hasNext()) {
                ((RuntimeShader) it.next()).setFloatUniform(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, getWidth(), getHeight());
            }
            updateRenderEffect();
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

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void playAnimTo(String str, float f) {
        IAnimator.DefaultImpls.playAnimTo(this, str, f);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void restartAnim(String str) {
        IAnimator.DefaultImpls.restartAnim(this, str);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void seekAnimNext(String str) {
        IAnimator.DefaultImpls.seekAnimNext(this, str);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void seekAnimTo(String str, float f) {
        IAnimator.DefaultImpls.seekAnimTo(this, str, f);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void seekAnimToEnd(String str) {
        IAnimator.DefaultImpls.seekAnimToEnd(this, str);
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

    public final void setFPS(Integer num) {
        this.fpsControl.setFPS(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(String str, T... tArr) {
        ((MultiPassShader) getAnimator()).setParameter(str, Arrays.copyOf(tArr, tArr.length));
    }

    public final void setRuntimeShaderListener(COERuntimeShaderListener cOERuntimeShaderListener) {
    }

    public final void start() {
        if (this.playing) {
            return;
        }
        this.playing = true;
        Choreographer.getInstance().postFrameCallback(this.frameCallback);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void stopAnim(String str) {
        IAnimator.DefaultImpls.stopAnim(this, str);
    }

    public final void updateRenderEffect() {
        if (((MultiPassShader) getAnimator()).supportMultiPass()) {
            setRenderEffect(((MultiPassShader) getAnimator()).getRenderEffect(getWidth(), getHeight()));
        }
    }

    public final RuntimeShader getShader() {
        return getShader(0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.vfxsdk.rsview.COERuntimeShaderView$frameCallback$1] */
    public COERuntimeShaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.shaderPaint = paint;
        this.utils = new Utils();
        this.fpsControl = new FpsControl();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.frameCallback = new Choreographer.FrameCallback() { // from class: com.oplus.vfxsdk.rsview.COERuntimeShaderView$frameCallback$1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                this.this$0.onDrawFrame(j);
                if (this.this$0.playing) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.vfxsdk.rsview.COERuntimeShaderView$frameCallback$1] */
    public COERuntimeShaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.shaderPaint = paint;
        this.utils = new Utils();
        this.fpsControl = new FpsControl();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.frameCallback = new Choreographer.FrameCallback() { // from class: com.oplus.vfxsdk.rsview.COERuntimeShaderView$frameCallback$1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                this.this$0.onDrawFrame(j);
                if (this.this$0.playing) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
    }

    public final COERuntimeShaderView load(String str, boolean z, boolean z2, RuntimeShaderOptions runtimeShaderOptions) {
        InputStream inputStreamOpen = getContext().getAssets().open(str);
        try {
            inputStreamOpen.getClass();
            load(inputStreamOpen, z, z2, runtimeShaderOptions);
            CloseableKt.closeFinally(inputStreamOpen, null);
            return this;
        } finally {
        }
    }

    public final COERuntimeShaderView load(String str, boolean z, boolean z2) {
        return load(str, z, z2, new RuntimeShaderOptions());
    }

    public final COERuntimeShaderView load(InputStream inputStream, boolean z, boolean z2) {
        return load(inputStream, z, z2, new RuntimeShaderOptions());
    }

    public final COERuntimeShaderView load(InputStream inputStream, boolean z, boolean z2, RuntimeShaderOptions runtimeShaderOptions) {
        return load(ByteStreamsKt.readBytes(inputStream), z, z2, runtimeShaderOptions);
    }
}
