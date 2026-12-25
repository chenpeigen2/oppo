package com.android.systemui.statusbar.gesture;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.InputEvent;
import android.view.MotionEvent;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GesturePointerEventListener extends GenericGestureDetector implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GesturePointerEventHandler";
    private Callbacks mCallbacks;
    private final Context mContext;
    private final int[] mDownPointerId;
    private final long[] mDownTime;
    private final float[] mDownX;
    private final float[] mDownY;
    private GestureDetector mFlingGestureDetector;
    private final Handler mHandler;
    private final Rect mSwipeStartThreshold;
    public int screenHeight;
    public int screenWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Callbacks {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public GesturePointerEventListener(Context context) {
        super("GesturePointerEventListener", context.getDisplayId());
        Companion.getClass();
        this.mContext = context;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mSwipeStartThreshold = new Rect();
        this.mDownPointerId = new int[32];
        this.mDownX = new float[32];
        this.mDownY = new float[32];
        this.mDownTime = new long[32];
    }

    public final void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "GesturePointerEventHandler:");
        printWriter.print(strM);
        printWriter.print("mDisplayCutoutTouchableRegionSize=");
        printWriter.println(0);
        printWriter.print(strM);
        printWriter.print("mSwipeStartThreshold=");
        printWriter.println(this.mSwipeStartThreshold);
        printWriter.print(strM);
        printWriter.print("mSwipeDistanceThreshold=");
        printWriter.println(0);
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    @Override // com.android.systemui.statusbar.gesture.GenericGestureDetector
    public void onInputEvent(InputEvent inputEvent) {
        boolean z = inputEvent instanceof MotionEvent;
    }

    public final void setCallbacks(Callbacks callbacks) {
    }

    public final void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public final void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
