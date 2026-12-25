package com.oplus.systemui.util;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.LogWindowBase;
import com.android.systemui.R;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import java.util.Collection;
import kotlin.text.StringsKt__StringBuilderJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogWindowUtils extends LogWindowBase {
    private StringBuilder buffLog;
    private final Context context;
    private final ContentObserver debugModeObserver;
    public boolean inited;
    private LinearLayout root;
    private TextView tv;

    public LogWindowUtils(Context context) {
        super(context);
        this.context = context;
        this.buffLog = new StringBuilder("");
        final Handler handler = new Handler();
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.util.LogWindowUtils$debugModeObserver$1
            public final void onChange(boolean z, Collection collection, int i, int i2) {
                LogWindowBase.Companion companion = LogWindowBase.Companion;
                companion.setDebugMode(Settings.System.getIntForUser(this.this$0.context.getContentResolver(), companion.getDEBUG_MODE_SETTING_KEY(), 0, i2) == 1);
                BluetoothUtils$$ExternalSyntheticOutline0.m("sysUi debugMode --> onChange: ", companion.getTAG(), LogWindowBase.isDebugMode);
            }
        };
        this.debugModeObserver = contentObserver;
        LogWindowBase.Companion companion = LogWindowBase.Companion;
        companion.setDebugMode(Settings.System.getIntForUser(context.getContentResolver(), companion.getDEBUG_MODE_SETTING_KEY(), 0, -2) == 1);
        ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor(companion.getDEBUG_MODE_SETTING_KEY()), contentObserver, -1);
    }

    @Override // com.android.systemui.LogWindowBase
    public void buffLog(String str) {
        if (LogWindowBase.getDebugAble()) {
            initLogWm();
            synchronized (this.buffLog) {
                this.buffLog.append("\n---" + str);
            }
        }
    }

    public final void initLogWm() {
        synchronized (LogWindowUtils.class) {
            try {
                if (!this.inited) {
                    this.inited = true;
                    WindowManager windowManager = (WindowManager) this.context.getSystemService("window");
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT;
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    layoutParams.gravity = 8388659;
                    layoutParams.flags = 65848;
                    layoutParams.privateFlags = 16;
                    layoutParams.format = -3;
                    layoutParams.setTitle("Log");
                    View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.log_window, (ViewGroup) null, false);
                    LinearLayout linearLayout = viewInflate instanceof LinearLayout ? (LinearLayout) viewInflate : null;
                    this.root = linearLayout;
                    if (linearLayout != null) {
                        linearLayout.setAlpha(LogWindowBase.Companion.getWIN_ALPHA());
                    }
                    LinearLayout linearLayout2 = this.root;
                    if (linearLayout2 != null) {
                        linearLayout2.setBackgroundColor(this.context.getResources().getColor(android.R.color.holo_green_dark, this.context.getTheme()));
                    }
                    windowManager.addView(this.root, layoutParams);
                }
                LinearLayout linearLayout3 = this.root;
                this.tv = linearLayout3 != null ? (TextView) linearLayout3.findViewById(R.id.tv1) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.LogWindowBase
    public void showLogText(String str) {
        if (LogWindowBase.getDebugAble()) {
            initLogWm();
            synchronized (this.buffLog) {
                StringsKt__StringBuilderJVMKt.clear(this.buffLog);
                TextView textView = this.tv;
                if (textView != null) {
                    textView.setText(str);
                }
            }
        }
    }
}
