package com.oplus.systemui.keyboardshortcuts;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.UserHandle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import src.com.oplus.systemui.keyboardshortcuts.guidedialog.OplusKeyboardGuideManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTabletKeyboardShortcutsGuideExImpl extends KeyboardShortcutsGuideEx {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_ACTION_SHOW_KEYBOARD_SHORTCUTS = "oplus.intent.action.SHOW_KEYBOARD_SHORTCUTS";
    private static final String OPLUS_INTENT_HARD_KEYBOARD_SETTINGS = "android.settings.HARD_KEYBOARD_SETTINGS";
    private static final String SETTINGS_PACKAGE = "com.android.settings";
    private static final String TAG = "OplusTabletKeyboardShortcutsGuideExImpl";
    private final BroadcastDispatcher broadcastDispatcher;
    private final ConfigurationController configurationController;
    private final ConfigurationController.ConfigurationListener configurationListener;
    private Context context;
    private COUIBottomSheetDialog couiBottomSheetDialog;
    private Context localContext;
    private String mCurrentKey;
    private Configuration mLastConfiguration = new Configuration();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusTabletKeyboardShortcutsGuideExImpl(Context context, BroadcastDispatcher broadcastDispatcher, ConfigurationController configurationController) {
        this.context = context;
        this.broadcastDispatcher = broadcastDispatcher;
        this.configurationController = configurationController;
        OplusTabletKeyboardShortcutsGuideExImpl$configurationListener$1 oplusTabletKeyboardShortcutsGuideExImpl$configurationListener$1 = new OplusTabletKeyboardShortcutsGuideExImpl$configurationListener$1();
        oplusTabletKeyboardShortcutsGuideExImpl$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = oplusTabletKeyboardShortcutsGuideExImpl$configurationListener$1;
    }

    public static final void access$onClick(OplusTabletKeyboardShortcutsGuideExImpl oplusTabletKeyboardShortcutsGuideExImpl) {
        try {
            Intent intent = new Intent(OPLUS_INTENT_HARD_KEYBOARD_SETTINGS);
            intent.setPackage("com.android.settings");
            intent.addFlags(335544320);
            Context context = oplusTabletKeyboardShortcutsGuideExImpl.localContext;
            if (context != null) {
                context.startActivityAsUser(intent, UserHandle.CURRENT);
            }
        } catch (ActivityNotFoundException unused) {
            Log.e(TAG, "ActivityNotFoundException");
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = oplusTabletKeyboardShortcutsGuideExImpl.couiBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
        }
    }

    public static final void access$onConfigChanged(OplusTabletKeyboardShortcutsGuideExImpl oplusTabletKeyboardShortcutsGuideExImpl, Configuration configuration) {
        COUIBottomSheetDialog cOUIBottomSheetDialog;
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, " onConfigChanged", null, 8);
        Configuration configuration2 = oplusTabletKeyboardShortcutsGuideExImpl.mLastConfiguration;
        int i = configuration2.uiMode & 48;
        int iUpdateFrom = configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration));
        if ((configuration.uiMode & 48) != i) {
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = oplusTabletKeyboardShortcutsGuideExImpl.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog2 == null || !cOUIBottomSheetDialog2.isShowing()) {
                return;
            }
            oplusTabletKeyboardShortcutsGuideExImpl.dismissKeyboardShortcutsGuideForTablet();
            oplusTabletKeyboardShortcutsGuideExImpl.showDialog();
            return;
        }
        if ((iUpdateFrom & 1024) == 0 || (cOUIBottomSheetDialog = oplusTabletKeyboardShortcutsGuideExImpl.couiBottomSheetDialog) == null || !cOUIBottomSheetDialog.isShowing()) {
            return;
        }
        oplusTabletKeyboardShortcutsGuideExImpl.dismissKeyboardShortcutsGuideForTablet();
        oplusTabletKeyboardShortcutsGuideExImpl.showDialog();
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx
    public final void dismissKeyboardShortcutsGuideForTablet() {
        OplusKeyboardGuideManager.INSTANCE.getClass();
        OplusKeyboardGuideManager.finishTransparentActivity();
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.couiBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
        }
        this.couiBottomSheetDialog = null;
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx
    public final void initialize() {
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, "init table", null, 8);
        this.mLastConfiguration = new Configuration();
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, new BroadcastReceiver() { // from class: com.oplus.systemui.keyboardshortcuts.OplusTabletKeyboardShortcutsGuideExImpl.initialize.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                OplusTabletKeyboardShortcutsGuideExImpl.this.mCurrentKey = intent.getStringExtra(OplusKeyBoardUtils.CURRENT_KEY);
                int intExtra = intent.getIntExtra(OplusKeyBoardUtils.SOURCE, -1);
                int keyboardShortModel = NavBarSettingsValueProxy.Companion.getKeyboardShortModel(context);
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(intExtra, " onReceive  Broadcast OPLUS_ACTION_SHOW_KEYBOARD_SHORTCUTS  mCurrentKey:", OplusTabletKeyboardShortcutsGuideExImpl.this.mCurrentKey, " ,source:", " ,currentKeyboardShortModel:");
                sbM4621m.append(keyboardShortModel);
                LogUtil.i$default(LogUtil.TAG_KEYBOARD, OplusTabletKeyboardShortcutsGuideExImpl.TAG, sbM4621m.toString(), null, 8);
                if (keyboardShortModel == -1) {
                    OplusTabletKeyboardShortcutsGuideExImpl.this.showDialog();
                } else if (keyboardShortModel == 2) {
                    LogUtil.i$default(LogUtil.TAG_KEYBOARD, OplusTabletKeyboardShortcutsGuideExImpl.TAG, "current is mac  return", null, 8);
                } else {
                    OplusTabletKeyboardShortcutsGuideExImpl oplusTabletKeyboardShortcutsGuideExImpl = OplusTabletKeyboardShortcutsGuideExImpl.this;
                    oplusTabletKeyboardShortcutsGuideExImpl.showTransparentDialog(oplusTabletKeyboardShortcutsGuideExImpl.mCurrentKey);
                }
            }
        }, new IntentFilter(OPLUS_ACTION_SHOW_KEYBOARD_SHORTCUTS), null, UserHandle.ALL, 0, 48);
        ConfigurationController configurationController = this.configurationController;
        if (configurationController != null) {
            configurationController.addCallback(this.configurationListener);
        }
        this.localContext = new ContextThemeWrapper(this.context, R.style.Theme.DeviceDefault.Settings);
    }

    public final void showDialog() {
        Context context;
        BottomSheetBehavior<FrameLayout> behavior;
        COUIPanelContentLayout dragableLinearLayout;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.couiBottomSheetDialog;
        int i = 1;
        if ((cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) && (context = this.localContext) != null) {
            COUIThemeOverlay.getInstance().applyThemeOverlays(context);
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = new COUIBottomSheetDialog(context, com.android.systemui.R.style.Keyboard_Shortcuts_DefaultBottomSheetDialog);
            this.couiBottomSheetDialog = cOUIBottomSheetDialog2;
            Window window = cOUIBottomSheetDialog2.getWindow();
            int i2 = 0;
            if (window != null) {
                window.setNavigationBarColor(0);
            }
            View viewInflate = LayoutInflater.from(context).inflate(com.android.systemui.R.layout.oplus_keyboard_shortcuts_tablet_guide_page, (ViewGroup) null);
            COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog3 != null) {
                cOUIBottomSheetDialog3.setContentView(viewInflate);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.couiBottomSheetDialog;
            ImageView dragView = (cOUIBottomSheetDialog4 == null || (dragableLinearLayout = cOUIBottomSheetDialog4.getDragableLinearLayout()) == null) ? null : dragableLinearLayout.getDragView();
            if (dragView != null) {
                dragView.setVisibility(8);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog5 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog5 != null) {
                Resources resources = context.getResources();
                cOUIBottomSheetDialog5.setWidth(resources != null ? (int) resources.getDimension(com.android.systemui.R.dimen.keyboard_shortcuts_switch_table_dialog_with) : -1);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog6 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog6 != null) {
                cOUIBottomSheetDialog6.setCanceledOnTouchOutside(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog7 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog7 != null && (behavior = cOUIBottomSheetDialog7.getBehavior()) != null) {
                behavior.setDraggable(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog8 = this.couiBottomSheetDialog;
            Window window2 = cOUIBottomSheetDialog8 != null ? cOUIBottomSheetDialog8.getWindow() : null;
            if (window2 != null) {
                window2.setType(2008);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog9 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog9 != null) {
                Window window3 = cOUIBottomSheetDialog9.getWindow();
                View decorView = window3 != null ? window3.getDecorView() : null;
                OnBackInvokedDispatcher onBackInvokedDispatcher = cOUIBottomSheetDialog9.getOnBackInvokedDispatcher();
                OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$1$1 oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$1$1 = new OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$1$1();
                oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$1$1.$dialog = cOUIBottomSheetDialog9;
                VarHandle.storeStoreFence();
                OplusNavBarUtils.invokedCallback(decorView, onBackInvokedDispatcher, oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$1$1);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog10 = this.couiBottomSheetDialog;
            if (cOUIBottomSheetDialog10 != null) {
                cOUIBottomSheetDialog10.show();
            }
            TextView textView = (TextView) viewInflate.findViewById(com.android.systemui.R.id.got_it);
            if (textView != null) {
                OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2 oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2 = new OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2(i2);
                oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2.this$0 = this;
                VarHandle.storeStoreFence();
                textView.setOnClickListener(oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(com.android.systemui.R.id.got_setting);
            if (textView2 != null) {
                OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2 oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$22 = new OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2(i);
                oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$22.this$0 = this;
                VarHandle.storeStoreFence();
                textView2.setOnClickListener(oplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$22);
            }
        }
    }

    public final void showTransparentDialog(String str) {
        Intent intent = new Intent(this.context, (Class<?>) OplusKeyBoardGuideTransparentActivity.class);
        intent.addFlags(268500992);
        intent.putExtra(OplusKeyBoardUtils.CURRENT_KEY, str);
        this.context.startActivityAsUser(intent, UserHandle.CURRENT);
    }
}
