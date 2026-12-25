package com.android.systemui.assist.ui;

import android.animation.ArgbEvaluator;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.assist.ui.PerimeterPathGuide;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class InvocationLightsView extends View implements NavigationBarTransitions.DarkIntensityListener {
    public final ArrayList mAssistInvocationLights;
    public final int mDarkColor;
    public final PerimeterPathGuide mGuide;
    public final int mLightColor;
    public NavigationBarController mNavigationBarController;
    public final Paint mPaint;
    public final Path mPath;
    public boolean mRegistered;
    public final int[] mScreenLocation;
    public boolean mUseNavBarColor;
    public final int mViewHeight;

    public InvocationLightsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mAssistInvocationLights = new ArrayList();
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mPath = new Path();
        this.mScreenLocation = new int[2];
        this.mRegistered = false;
        this.mUseNavBarColor = true;
        int iConvertDpToPx = DisplayUtils.convertDpToPx(3.0f, context);
        paint.setStrokeWidth(iConvertDpToPx);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setAntiAlias(true);
        Display display = context.getDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        int rotation = display.getRotation();
        int i3 = (rotation == 0 || rotation == 2) ? displayMetrics.widthPixels : displayMetrics.heightPixels;
        Display display2 = context.getDisplay();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        display2.getRealMetrics(displayMetrics2);
        int rotation2 = display2.getRotation();
        int i4 = (rotation2 == 0 || rotation2 == 2) ? displayMetrics2.heightPixels : displayMetrics2.widthPixels;
        CircularCornerPathRenderer circularCornerPathRenderer = new CircularCornerPathRenderer(context);
        PerimeterPathGuide perimeterPathGuide = new PerimeterPathGuide();
        perimeterPathGuide.mScratchPathMeasure = new PathMeasure(new Path(), false);
        perimeterPathGuide.mRotation = 0;
        perimeterPathGuide.mCornerPathRenderer = circularCornerPathRenderer;
        perimeterPathGuide.mDeviceWidthPx = i3;
        perimeterPathGuide.mDeviceHeightPx = i4;
        perimeterPathGuide.mTopCornerRadiusPx = DisplayUtils.getCornerRadiusTop(context);
        perimeterPathGuide.mBottomCornerRadiusPx = DisplayUtils.getCornerRadiusBottom(context);
        perimeterPathGuide.mEdgeInset = iConvertDpToPx / 2;
        perimeterPathGuide.mRegions = new PerimeterPathGuide.RegionAttributes[8];
        int i5 = 0;
        while (true) {
            PerimeterPathGuide.RegionAttributes[] regionAttributesArr = perimeterPathGuide.mRegions;
            if (i5 >= regionAttributesArr.length) {
                break;
            }
            regionAttributesArr[i5] = new PerimeterPathGuide.RegionAttributes();
            i5++;
        }
        perimeterPathGuide.computeRegions();
        VarHandle.storeStoreFence();
        this.mGuide = perimeterPathGuide;
        this.mViewHeight = Math.max(Math.max(DisplayUtils.getCornerRadiusBottom(context), DisplayUtils.getCornerRadiusTop(context)), DisplayUtils.convertDpToPx(3.0f, context));
        int themeAttr = Utils.getThemeAttr(R.attr.darkIconTheme, ((View) this).mContext);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(((View) this).mContext, Utils.getThemeAttr(R.attr.lightIconTheme, ((View) this).mContext));
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(((View) this).mContext, themeAttr);
        this.mLightColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper);
        this.mDarkColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper2);
        for (int i6 = 0; i6 < 4; i6++) {
            ArrayList arrayList = this.mAssistInvocationLights;
            EdgeLight edgeLight = new EdgeLight();
            edgeLight.mColor = 0;
            edgeLight.mStart = 0.0f;
            edgeLight.mLength = 0.0f;
            arrayList.add(edgeLight);
        }
    }

    public final void attemptRegisterNavBarListener() {
        NavigationBarController navigationBarController;
        NavigationBar defaultNavigationBar;
        if (this.mRegistered || (navigationBarController = this.mNavigationBarController) == null || (defaultNavigationBar = navigationBarController.getDefaultNavigationBar()) == null || defaultNavigationBar.getBarTransitions() == null) {
            return;
        }
        NavigationBarTransitions barTransitions = defaultNavigationBar.getBarTransitions();
        barTransitions.mDarkIntensityListeners.add(this);
        updateDarkness(barTransitions.mLightTransitionsController.getCurrentDarkIntensity());
        this.mRegistered = true;
    }

    public final void attemptUnregisterNavBarListener() {
        NavigationBarController navigationBarController;
        NavigationBar defaultNavigationBar;
        if (!this.mRegistered || (navigationBarController = this.mNavigationBarController) == null || (defaultNavigationBar = navigationBarController.getDefaultNavigationBar()) == null || defaultNavigationBar.getBarTransitions() == null) {
            return;
        }
        defaultNavigationBar.getBarTransitions().mDarkIntensityListeners.remove(this);
        this.mRegistered = false;
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarTransitions.DarkIntensityListener
    public final void onDarkIntensity(float f) {
        updateDarkness(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        getLocationOnScreen(this.mScreenLocation);
        int[] iArr = this.mScreenLocation;
        int i = 0;
        canvas.translate(-iArr[0], -iArr[1]);
        if (this.mUseNavBarColor) {
            ArrayList arrayList = this.mAssistInvocationLights;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                renderLight((EdgeLight) obj, canvas);
            }
            return;
        }
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(0), canvas);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(3), canvas);
        this.mPaint.setStrokeCap(Paint.Cap.BUTT);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(1), canvas);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(2), canvas);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        getLayoutParams().height = this.mViewHeight;
        requestLayout();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mGuide.setRotation(getContext().getDisplay().getRotation());
    }

    public final void renderLight(EdgeLight edgeLight, Canvas canvas) {
        float f = 0.0f;
        if (edgeLight.getLength() > 0.0f) {
            PerimeterPathGuide perimeterPathGuide = this.mGuide;
            Path path = this.mPath;
            float start = edgeLight.getStart();
            float length = edgeLight.getLength() + edgeLight.getStart();
            perimeterPathGuide.getClass();
            path.reset();
            float f2 = ((start % 1.0f) + 1.0f) % 1.0f;
            float f3 = ((length % 1.0f) + 1.0f) % 1.0f;
            if (f2 > f3) {
                perimeterPathGuide.strokeSegmentInternal(path, f2, 1.0f);
            } else {
                f = f2;
            }
            perimeterPathGuide.strokeSegmentInternal(path, f, f3);
            this.mPaint.setColor(edgeLight.getColor());
            canvas.drawPath(this.mPath, this.mPaint);
        }
    }

    public void setColors(@Nullable Integer num) {
        if (num == null) {
            this.mUseNavBarColor = true;
            this.mPaint.setStrokeCap(Paint.Cap.BUTT);
            attemptRegisterNavBarListener();
            return;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = num.intValue();
        int iIntValue3 = num.intValue();
        int iIntValue4 = num.intValue();
        this.mUseNavBarColor = false;
        attemptUnregisterNavBarListener();
        ((EdgeLight) this.mAssistInvocationLights.get(0)).setColor(iIntValue);
        ((EdgeLight) this.mAssistInvocationLights.get(1)).setColor(iIntValue2);
        ((EdgeLight) this.mAssistInvocationLights.get(2)).setColor(iIntValue3);
        ((EdgeLight) this.mAssistInvocationLights.get(3)).setColor(iIntValue4);
    }

    public final void setLight(float f, float f2, int i) {
        if (i < 0 || i >= 4) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "invalid invocation light index: ", "InvocationLightsView");
        }
        ((EdgeLight) this.mAssistInvocationLights.get(i)).setEndpoints(f, f2);
    }

    public void setNavigationBarController(NavigationBarController navigationBarController) {
        this.mNavigationBarController = navigationBarController;
    }

    public final void updateDarkness(float f) {
        if (this.mUseNavBarColor) {
            int iIntValue = ((Integer) ArgbEvaluator.getInstance().evaluate(f, Integer.valueOf(this.mLightColor), Integer.valueOf(this.mDarkColor))).intValue();
            ArrayList arrayList = this.mAssistInvocationLights;
            int size = arrayList.size();
            boolean color = true;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                color &= ((EdgeLight) obj).setColor(iIntValue);
            }
            if (color) {
                invalidate();
            }
        }
    }

    public InvocationLightsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InvocationLightsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public InvocationLightsView(Context context) {
        this(context, null);
    }
}
