package com.oplus.sysuiinlineview.host.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SysUiInlineSurfaceView extends SurfaceView implements SurfaceHolder.Callback {
    private final String TAG;
    private SurfaceControlViewHost.SurfacePackage mSurfacePackage;

    public /* synthetic */ SysUiInlineSurfaceView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
        return this.mSurfacePackage;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void notifySurfacePackageConfigurationChanged(Configuration configuration) {
        Object objM10817constructorimpl;
        if (configuration == null) {
            Log.e(this.TAG, "notifySurfacePackageConfigurationChanged: newConfig is null");
            return;
        }
        if (!isAttachedToWindow()) {
            Log.d(this.TAG, "notifySurfacePackageConfigurationChanged: has not attached to window");
            return;
        }
        SurfaceControlViewHost.SurfacePackage surfacePackage = getSurfacePackage();
        if (surfacePackage == null) {
            return;
        }
        try {
            surfacePackage.notifyConfigurationChanged(configuration);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(getTAG(), "notifySurfacePackageConfigurationChanged failed!", thM10818exceptionOrNullimpl);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d(this.TAG, "onAttachedToWindow: ");
        getHolder().addCallback(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d(this.TAG, "onConfigurationChanged: ");
        notifySurfacePackageConfigurationChanged(configuration);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d(this.TAG, "onDetachedFromWindow: ");
        getHolder().removeCallback(this);
        setSurfacePackage(null);
    }

    @Override // android.view.SurfaceView
    public void setChildSurfacePackage(SurfaceControlViewHost.SurfacePackage surfacePackage) {
        super.setChildSurfacePackage(surfacePackage);
        Log.d(this.TAG, Intrinsics.stringPlus(surfacePackage, "setChildSurfacePackage: "));
        setSurfacePackage(surfacePackage);
    }

    public final void setSurfacePackage(SurfaceControlViewHost.SurfacePackage surfacePackage) {
        this.mSurfacePackage = surfacePackage;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Fragment$5$$ExternalSyntheticOutline0.m(i3, this.TAG, FloatList$$ExternalSyntheticOutline0.m("surfaceChanged: format=", i, i2, ", width=", ", height="));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Log.d(this.TAG, "surfaceCreated: ");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.d(this.TAG, "surfaceDestroyed: ");
    }

    public SysUiInlineSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public SysUiInlineSurfaceView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public SysUiInlineSurfaceView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public SysUiInlineSurfaceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.TAG = getClass().getSimpleName();
    }
}
