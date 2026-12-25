package com.oplus.systemui.flashlight.colortemerature;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.Log;
import android.view.ViewGroup;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusColorTemperatureController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusColorTemperatureController";
    private final ColorTemperatureCallBack callback;
    private ViewGroup colorTemperatureContainer;
    private ViewGroup colorTemperatureContainerLand;
    private COUISeekBar colorTemperatureSlider;
    private COUISeekBar colorTemperatureSliderLand;
    private final ArrayList<Integer> colors;
    private final Context context;
    private volatile Function1 liteEffectColorTemperatureListener;
    public int memoryColorTemperature = 10;
    public int memoryProgress = 11;
    public boolean seekBarDragged;
    private final OplusColorTemperatureController$seekBarListener$1 seekBarListener;
    private final ColorStateList seekBarProgressColor;
    private final ColorStateList seekBarThumbColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ColorTemperatureCallBack {
        boolean getNightLightOpened();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusColorTemperatureController(Context context, ColorTemperatureCallBack colorTemperatureCallBack) {
        this.context = context;
        this.callback = colorTemperatureCallBack;
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.colors = arrayList;
        this.seekBarProgressColor = ColorStateList.valueOf(context.getColor(R.color.qs_flashlight_color_temperature_seekbar_progress));
        this.seekBarThumbColor = ColorStateList.valueOf(-1);
        OplusColorTemperatureController$seekBarListener$1 oplusColorTemperatureController$seekBarListener$1 = new OplusColorTemperatureController$seekBarListener$1();
        oplusColorTemperatureController$seekBarListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.seekBarListener = oplusColorTemperatureController$seekBarListener$1;
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_1)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_2)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_3)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_4)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_5)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_6)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_7)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_8)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_9)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_10)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_11)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_12)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_13)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_14)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_15)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_16)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_17)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_18)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_19)));
        arrayList.add(Integer.valueOf(context.getColor(R.color.oplus_color_temperature_bar_level_color_20)));
    }

    public final void destroy() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusColorTemperatureController-->destroy");
        }
        this.liteEffectColorTemperatureListener = null;
        COUISeekBar cOUISeekBar = this.colorTemperatureSlider;
        if (cOUISeekBar != null) {
            cOUISeekBar.setOnSeekBarChangeListener((COUISeekBar.OnSeekBarChangeListener) null);
        }
        COUISeekBar cOUISeekBar2 = this.colorTemperatureSliderLand;
        if (cOUISeekBar2 != null) {
            cOUISeekBar2.setOnSeekBarChangeListener((COUISeekBar.OnSeekBarChangeListener) null);
        }
        ViewGroup viewGroup = this.colorTemperatureContainer;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.colorTemperatureContainerLand;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        this.colorTemperatureSlider = null;
        this.colorTemperatureContainer = null;
        this.colorTemperatureSliderLand = null;
        this.colorTemperatureContainerLand = null;
    }

    public final int getColorTemperatureColor() {
        return this.colors.get((this.callback.getNightLightOpened() ? 3 : this.memoryColorTemperature) - 1).intValue();
    }

    public final ViewGroup getColorTemperatureContainerLand() {
        return this.colorTemperatureContainerLand;
    }

    public final COUISeekBar getColorTemperatureSlider() {
        return this.colorTemperatureSlider;
    }

    public final COUISeekBar getColorTemperatureSliderLand() {
        return this.colorTemperatureSliderLand;
    }

    public final ArrayList<Integer> getColors() {
        return this.colors;
    }

    public final int getDefaultColorTemperatureAfterOffset() {
        return 80;
    }

    public final Function1 getLiteEffectColorTemperatureListener() {
        return this.liteEffectColorTemperatureListener;
    }

    public final int getMemoryColorTemperature() {
        return this.memoryColorTemperature;
    }

    public final int getMemoryColorTemperatureAfterOffset() {
        return this.memoryColorTemperature << 3;
    }

    public final int getNightLightColorTemperatureAfterOffset() {
        return 24;
    }

    public final boolean getSeekBarDragged() {
        return this.seekBarDragged;
    }

    public final void init(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.oplus_color_temperture_layout);
        this.colorTemperatureContainer = viewGroup2;
        if (viewGroup2 != null) {
            this.colorTemperatureSlider = (COUISeekBar) viewGroup2.findViewById(R.id.oplus_color_temperature_slider_seekbar);
        }
        this.colorTemperatureSliderLand = null;
        this.colorTemperatureContainerLand = null;
        refreshSeekBarUi();
        COUISeekBar cOUISeekBar = this.colorTemperatureSlider;
        if (cOUISeekBar != null) {
            cOUISeekBar.setOnSeekBarChangeListener(this.seekBarListener);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusColorTemperatureController-->".concat("init :container:" + this.colorTemperatureContainer + " seekbar:" + this.colorTemperatureSlider));
        }
    }

    public final void initSeekBar(COUISeekBar cOUISeekBar, int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, " progress:", "  min:1  max:21", "OplusColorTemperatureController-->", "SystemUi--QuickSettings");
        }
        cOUISeekBar.setSupportDeformation(false);
        cOUISeekBar.setMax(21);
        cOUISeekBar.setMin(1);
        cOUISeekBar.setProgress(i);
        cOUISeekBar.setProgressColor(this.seekBarProgressColor);
        cOUISeekBar.setThumbColor(this.seekBarThumbColor);
    }

    public final void notifyLiteEffectColorTemperature() {
        Function1 function1 = this.liteEffectColorTemperatureListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.memoryColorTemperature));
        }
    }

    public final void onNightLightOpened(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onNightLightOpened:", "OplusColorTemperatureController-->", "SystemUi--QuickSettings", z);
        }
        if (z) {
            this.memoryColorTemperature = 3;
            this.memoryProgress = 3;
        } else {
            this.memoryColorTemperature = 10;
            this.memoryProgress = 11;
        }
        notifyLiteEffectColorTemperature();
    }

    public final void refreshSeekBarUi() {
        int i = this.callback.getNightLightOpened() ? 3 : this.memoryProgress;
        COUISeekBar cOUISeekBar = this.colorTemperatureSlider;
        if (cOUISeekBar != null) {
            initSeekBar(cOUISeekBar, i);
        }
        COUISeekBar cOUISeekBar2 = this.colorTemperatureSliderLand;
        if (cOUISeekBar2 != null) {
            initSeekBar(cOUISeekBar2, i);
        }
        notifyLiteEffectColorTemperature();
    }

    public final void setColorTemperatureContainerLand(ViewGroup viewGroup) {
        this.colorTemperatureContainerLand = viewGroup;
    }

    public final void setColorTemperatureSlider(COUISeekBar cOUISeekBar) {
        this.colorTemperatureSlider = cOUISeekBar;
    }

    public final void setColorTemperatureSliderLand(COUISeekBar cOUISeekBar) {
        this.colorTemperatureSliderLand = cOUISeekBar;
    }

    public final void setLiteEffectColorTemperatureListener(Function1 function1) {
        this.liteEffectColorTemperatureListener = function1;
    }
}
