package com.android.systemui.reardisplay;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.haptics.slider.HapticSlider;
import com.android.systemui.haptics.slider.HapticSliderPlugin;
import com.android.systemui.haptics.slider.HapticSliderViewBinder;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.time.SystemClock;
import com.google.android.msdl.domain.MSDLPlayer;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RearDisplayInnerDialogDelegate implements SystemUIDialog.Delegate {
    private final MSDLPlayer msdlPlayer;
    private final Runnable onCanceledRunnable;
    private final Context rearDisplayContext;
    private final SliderHapticFeedbackConfig sliderHapticFeedbackConfig = new SliderHapticFeedbackConfig(0.0f, 0.2f, 0.25f, 0.05f, 5, 200.0f, 0.05f, 0.0f, null, FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR);
    private final SeekableSliderTrackerConfig sliderTrackerConfig = new SeekableSliderTrackerConfig(0.02f, 0.01f, 0.99f, 100);
    private final SystemClock systemClock;
    private final SystemUIDialog.Factory systemUIDialogFactory;
    public final boolean touchExplorationEnabled;
    private final VibratorHelper vibratorHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RearDisplayInnerDialogDelegate create(Context context, Runnable runnable, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SeekBarListener implements SeekBar.OnSeekBarChangeListener {
        private final HapticSliderPlugin hapticSliderPlugin;
        public int lastProgress;
        private final Runnable onCanceledRunnable;
        public int secondLastProgress;

        public SeekBarListener(HapticSliderPlugin hapticSliderPlugin, Runnable runnable) {
            this.hapticSliderPlugin = hapticSliderPlugin;
            this.onCanceledRunnable = runnable;
        }

        public final int getLastProgress() {
            return this.lastProgress;
        }

        public final int getSecondLastProgress() {
            return this.secondLastProgress;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.hapticSliderPlugin.onProgressChanged(i, z);
            if (i == 100 && this.lastProgress != 0) {
                this.onCanceledRunnable.run();
            }
            this.secondLastProgress = this.lastProgress;
            this.lastProgress = i;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            this.hapticSliderPlugin.onStartTrackingTouch();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            this.hapticSliderPlugin.onStopTrackingTouch();
            if (this.lastProgress < 100 || this.secondLastProgress == 0) {
                this.lastProgress = 0;
                this.secondLastProgress = 0;
                if (seekBar != null) {
                    seekBar.setProgress(0);
                }
            }
        }

        public final void setLastProgress(int i) {
            this.lastProgress = i;
        }

        public final void setSecondLastProgress(int i) {
            this.secondLastProgress = i;
        }
    }

    public RearDisplayInnerDialogDelegate(SystemUIDialog.Factory factory, Context context, boolean z, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, Runnable runnable) {
        this.systemUIDialogFactory = factory;
        this.rearDisplayContext = context;
        this.touchExplorationEnabled = z;
        this.vibratorHelper = vibratorHelper;
        this.msdlPlayer = mSDLPlayer;
        this.systemClock = systemClock;
        this.onCanceledRunnable = runnable;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.systemUIDialogFactory;
        Context context = this.rearDisplayContext;
        factory.getClass();
        int i = SystemUIDialog.$r8$clinit;
        return factory.create(this, context, R.style.Theme_SystemUI_Dialog, true, false);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        systemUIDialog.setContentView(R.layout.activity_rear_display_enabled);
        systemUIDialog.setCanceledOnTouchOutside(false);
        Button button = (Button) systemUIDialog.requireViewById(R.id.cancel_button);
        boolean z = this.touchExplorationEnabled;
        if (z) {
            button.setVisibility(0);
            RearDisplayInnerDialogDelegate$onCreate$1$1$1 rearDisplayInnerDialogDelegate$onCreate$1$1$1 = new RearDisplayInnerDialogDelegate$onCreate$1$1$1();
            rearDisplayInnerDialogDelegate$onCreate$1$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(rearDisplayInnerDialogDelegate$onCreate$1$1$1);
        }
        TextView textView = (TextView) systemUIDialog.requireViewById(R.id.seekbar_instructions);
        if (z) {
            textView.setVisibility(8);
        }
        SeekBar seekBar = (SeekBar) systemUIDialog.requireViewById(R.id.seekbar);
        if (z) {
            seekBar.setVisibility(8);
            return;
        }
        VibratorHelper vibratorHelper = this.vibratorHelper;
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        SystemClock systemClock = this.systemClock;
        seekBar.getClass();
        HapticSliderPlugin hapticSliderPlugin = new HapticSliderPlugin(vibratorHelper, mSDLPlayer, systemClock, new HapticSlider.SeekBar(seekBar), this.sliderHapticFeedbackConfig, this.sliderTrackerConfig);
        HapticSliderViewBinder.bind(seekBar, hapticSliderPlugin);
        RearDisplayInnerDialogDelegate$onCreate$1$3$1 rearDisplayInnerDialogDelegate$onCreate$1$3$1 = new RearDisplayInnerDialogDelegate$onCreate$1$3$1();
        rearDisplayInnerDialogDelegate$onCreate$1$3$1.$hapticSliderPlugin = hapticSliderPlugin;
        VarHandle.storeStoreFence();
        seekBar.setOnTouchListener(rearDisplayInnerDialogDelegate$onCreate$1$3$1);
        seekBar.setOnSeekBarChangeListener(new SeekBarListener(hapticSliderPlugin, this.onCanceledRunnable));
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }
}
