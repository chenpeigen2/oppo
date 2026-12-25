package com.android.systemui.accessibility.fontscaling;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.common.ui.view.SeekBarWithIconButtonsView;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FontScalingDialogDelegate implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    private static final String OFF = "0";
    private static final String ON = "1";
    public static boolean fontSizeHasBeenChangedFromTile;
    private final DelayableExecutor backgroundDelayableExecutor;
    private Runnable cancelUpdateFontScaleRunnable;
    private final Configuration configuration;
    private final Context context;
    public Button doneButton;
    private final FontScalingDialogDelegate$fontSizeObserver$1 fontSizeObserver;
    private AtomicInteger lastProgress = new AtomicInteger(-1);
    public long lastUpdateTime;
    private final LayoutInflater layoutInflater;
    private final SecureSettings secureSettings;
    public SeekBarWithIconButtonsView seekBarWithIconButtonsView;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final String[] strEntryValues;
    private final SystemClock systemClock;
    private final SystemSettings systemSettings;
    private final SystemUIDialog.Factory systemUIDialogFactory;
    public TextView title;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$onCreate$1, reason: invalid class name */
    public final class AnonymousClass1 implements SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener {
        public /* synthetic */ FontScalingDialogDelegate this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.this$0.createTextPreview(i);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.android.systemui.common.ui.view.SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener
        public final void onUserInteractionFinalized(SeekBar seekBar, int i) {
            FontScalingDialogDelegate fontScalingDialogDelegate = this.this$0;
            if (i == 1) {
                FontScalingDialogDelegate.access$changeFontSize(fontScalingDialogDelegate, seekBar.getProgress(), 300L);
            } else {
                FontScalingDialogDelegate.access$changeFontSize(fontScalingDialogDelegate, seekBar.getProgress(), 100L);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$dialog.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$fontSizeObserver$1] */
    public FontScalingDialogDelegate(Context context, SystemUIDialog.Factory factory, LayoutInflater layoutInflater, SystemSettings systemSettings, SecureSettings secureSettings, SystemClock systemClock, UserTracker userTracker, final Handler handler, DelayableExecutor delayableExecutor, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        this.context = context;
        this.systemUIDialogFactory = factory;
        this.layoutInflater = layoutInflater;
        this.systemSettings = systemSettings;
        this.secureSettings = secureSettings;
        this.systemClock = systemClock;
        this.userTracker = userTracker;
        this.backgroundDelayableExecutor = delayableExecutor;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.strEntryValues = context.getResources().getStringArray(R.array.entryvalues_font_size);
        this.configuration = new Configuration(context.getResources().getConfiguration());
        this.fontSizeObserver = new ContentObserver(handler) { // from class: com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$fontSizeObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                FontScalingDialogDelegate fontScalingDialogDelegate = this;
                ((SystemClockImpl) fontScalingDialogDelegate.systemClock).getClass();
                fontScalingDialogDelegate.lastUpdateTime = android.os.SystemClock.elapsedRealtime();
            }
        };
    }

    public static final void access$changeFontSize(FontScalingDialogDelegate fontScalingDialogDelegate, int i, long j) {
        if (i != fontScalingDialogDelegate.lastProgress.get()) {
            fontScalingDialogDelegate.lastProgress.set(i);
            if (!fontSizeHasBeenChangedFromTile) {
                DelayableExecutor delayableExecutor = fontScalingDialogDelegate.backgroundDelayableExecutor;
                FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$1 = new FontScalingDialogDelegate$changeFontSize$1(0);
                fontScalingDialogDelegate$changeFontSize$1.this$0 = fontScalingDialogDelegate;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(fontScalingDialogDelegate$changeFontSize$1);
                fontSizeHasBeenChangedFromTile = true;
            }
            Button button = fontScalingDialogDelegate.doneButton;
            if (button == null) {
                button = null;
            }
            button.setEnabled(false);
            ((SystemClockImpl) fontScalingDialogDelegate.systemClock).getClass();
            if (android.os.SystemClock.elapsedRealtime() - fontScalingDialogDelegate.lastUpdateTime < 800) {
                j += 800;
            }
            Runnable runnable = fontScalingDialogDelegate.cancelUpdateFontScaleRunnable;
            if (runnable != null) {
                runnable.run();
            }
            DelayableExecutor delayableExecutor2 = fontScalingDialogDelegate.backgroundDelayableExecutor;
            FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$12 = new FontScalingDialogDelegate$changeFontSize$1(3);
            fontScalingDialogDelegate$changeFontSize$12.this$0 = fontScalingDialogDelegate;
            VarHandle.storeStoreFence();
            fontScalingDialogDelegate.cancelUpdateFontScaleRunnable = delayableExecutor2.executeDelayed(fontScalingDialogDelegate$changeFontSize$12, j);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        systemUIDialog.setTitle(R.string.font_scaling_dialog_title);
        systemUIDialog.setView(this.layoutInflater.inflate(R.layout.font_scaling_dialog, (ViewGroup) null));
        systemUIDialog.setButton(-1, R.string.quick_settings_done, null, true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        return this.systemUIDialogFactory.create(this.shadeDialogContextInteractor.getContext(), this);
    }

    public final void createTextPreview(int i) {
        Configuration configuration = new Configuration(this.configuration);
        configuration.fontScale = Float.parseFloat(this.strEntryValues[i]);
        Context contextCreateConfigurationContext = this.context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getTheme().setTo(this.context.getTheme());
        TextView textView = this.title;
        if (textView == null) {
            textView = null;
        }
        textView.setTextSize(0, contextCreateConfigurationContext.getResources().getDimension(R.dimen.dialog_title_text_size));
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
    public void onConfigurationChanged(SystemUIDialog systemUIDialog, Configuration configuration) {
        int iDiff = configuration.diff(this.configuration);
        this.configuration.setTo(configuration);
        if ((iDiff & 1073741824) != 0) {
            TextView textView = this.title;
            if (textView == null) {
                textView = null;
            }
            FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$1 = new FontScalingDialogDelegate$changeFontSize$1(1);
            fontScalingDialogDelegate$changeFontSize$1.this$0 = this;
            VarHandle.storeStoreFence();
            textView.post(fontScalingDialogDelegate$changeFontSize$1);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) throws NumberFormatException {
        int length;
        this.title = (TextView) systemUIDialog.requireViewById(android.R.id.autofill_save_no);
        this.doneButton = (Button) systemUIDialog.requireViewById(android.R.id.button1);
        this.seekBarWithIconButtonsView = (SeekBarWithIconButtonsView) systemUIDialog.requireViewById(R.id.font_scaling_slider);
        String[] strArr = this.strEntryValues;
        String[] strArr2 = new String[strArr.length];
        int length2 = strArr.length;
        for (int i = 0; i < length2; i++) {
            strArr2[i] = this.context.getResources().getString(R.string.font_scale_percentage, Integer.valueOf(MathKt.roundToInt(Float.parseFloat(this.strEntryValues[i]) * 100.0f)));
        }
        SeekBarWithIconButtonsView seekBarWithIconButtonsView = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView == null) {
            seekBarWithIconButtonsView = null;
        }
        seekBarWithIconButtonsView.setProgressStateLabels(strArr2);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView2 = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView2 == null) {
            seekBarWithIconButtonsView2 = null;
        }
        seekBarWithIconButtonsView2.setMax(this.strEntryValues.length - 1);
        float floatForUser = this.systemSettings.getFloatForUser("font_scale", 1.0f, this.userTracker.getUserId());
        AtomicInteger atomicInteger = this.lastProgress;
        float f = Float.parseFloat(this.strEntryValues[0]);
        int length3 = this.strEntryValues.length;
        int i2 = 1;
        while (true) {
            String[] strArr3 = this.strEntryValues;
            if (i2 >= length3) {
                length = strArr3.length - 1;
                break;
            }
            float f2 = Float.parseFloat(strArr3[i2]);
            if (floatForUser < DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, 0.5f, f)) {
                length = i2 - 1;
                break;
            } else {
                i2++;
                f = f2;
            }
        }
        atomicInteger.set(length);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView3 = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView3 == null) {
            seekBarWithIconButtonsView3 = null;
        }
        seekBarWithIconButtonsView3.setProgress(this.lastProgress.get());
        SeekBarWithIconButtonsView seekBarWithIconButtonsView4 = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView4 == null) {
            seekBarWithIconButtonsView4 = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        seekBarWithIconButtonsView4.setOnSeekBarWithIconButtonsChangeListener(anonymousClass1);
        Button button = this.doneButton;
        Button button2 = button != null ? button : null;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(anonymousClass2);
        this.systemSettings.registerContentObserverSync("font_scale", this.fontSizeObserver);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStop(SystemUIDialog systemUIDialog) {
        Runnable runnable = this.cancelUpdateFontScaleRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.cancelUpdateFontScaleRunnable = null;
        this.systemSettings.unregisterContentObserverSync(this.fontSizeObserver);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    public final void updateFontScale() {
        if (this.systemSettings.putStringForUser("font_scale", this.strEntryValues[this.lastProgress.get()], this.userTracker.getUserId())) {
            return;
        }
        TextView textView = this.title;
        if (textView == null) {
            textView = null;
        }
        FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$1 = new FontScalingDialogDelegate$changeFontSize$1(2);
        fontScalingDialogDelegate$changeFontSize$1.this$0 = this;
        VarHandle.storeStoreFence();
        textView.post(fontScalingDialogDelegate$changeFontSize$1);
    }

    public final void updateSecureSettingsIfNeeded() {
        if (Intrinsics.areEqual(this.secureSettings.getStringForUser("accessibility_font_scaling_has_been_changed", this.userTracker.getUserId()), "1")) {
            return;
        }
        this.secureSettings.putStringForUser("accessibility_font_scaling_has_been_changed", "1", this.userTracker.getUserId());
    }
}
