package com.oplus.systemui.keyboardshortcuts;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyboardShortcutsGuideExImpl extends KeyboardShortcutsGuideEx {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_ACTION_SHOW_KEYBOARD_SHORTCUTS = "oplus.intent.action.SHOW_KEYBOARD_SHORTCUTS";
    private static final String OPLUS_INTENT_HARD_KEYBOARD_SETTINGS = "android.settings.HARD_KEYBOARD_SETTINGS";
    private static final String SETTINGS_PACKAGE = "com.android.settings";
    private static final String TAG = "TabletKeyboardShortcutsGuideExImpl";
    private final BroadcastDispatcher broadcastDispatcher;
    private final ConfigurationController configurationController;
    private final ConfigurationController.ConfigurationListener configurationListener;
    private Context context;
    private AlertDialog mBottomAlertDialog;
    private COUIAlertDialogBuilder mBottomAlertDialogBuilder;
    private String mCurrentKey;
    private final DialogInterface.OnClickListener singleChoiceListItemClickListener;
    public int selectKeyBoardMode = -1;
    public int keyboardShortModel = -1;
    private Configuration mLastConfiguration = new Configuration();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class KeyboardDialogConfig {
        private final boolean[] checkboxStates;
        public final int defaultSelectKeyBoardMode;
        private final boolean[] disableStatus;
        private final CharSequence[] stringSummary;
        private final String[] stringTitle;

        public KeyboardDialogConfig(String[] strArr, CharSequence[] charSequenceArr, boolean[] zArr, boolean[] zArr2, int i) {
            this.stringTitle = strArr;
            this.stringSummary = charSequenceArr;
            this.checkboxStates = zArr;
            this.disableStatus = zArr2;
            this.defaultSelectKeyBoardMode = i;
        }

        public final String[] component1() {
            return this.stringTitle;
        }

        public final CharSequence[] component2() {
            return this.stringSummary;
        }

        public final boolean[] component3() {
            return this.checkboxStates;
        }

        public final boolean[] component4() {
            return this.disableStatus;
        }

        public final KeyboardDialogConfig copy(String[] strArr, CharSequence[] charSequenceArr, boolean[] zArr, boolean[] zArr2, int i) {
            return new KeyboardDialogConfig(strArr, charSequenceArr, zArr, zArr2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!KeyboardDialogConfig.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            KeyboardDialogConfig keyboardDialogConfig = (KeyboardDialogConfig) obj;
            return this.defaultSelectKeyBoardMode == keyboardDialogConfig.defaultSelectKeyBoardMode && Arrays.equals(this.stringTitle, keyboardDialogConfig.stringTitle) && Arrays.equals(this.stringSummary, keyboardDialogConfig.stringSummary) && Arrays.equals(this.checkboxStates, keyboardDialogConfig.checkboxStates) && Arrays.equals(this.disableStatus, keyboardDialogConfig.disableStatus);
        }

        public final boolean[] getCheckboxStates() {
            return this.checkboxStates;
        }

        public final int getDefaultSelectKeyBoardMode() {
            return this.defaultSelectKeyBoardMode;
        }

        public final boolean[] getDisableStatus() {
            return this.disableStatus;
        }

        public final CharSequence[] getStringSummary() {
            return this.stringSummary;
        }

        public final String[] getStringTitle() {
            return this.stringTitle;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.disableStatus) + ((Arrays.hashCode(this.checkboxStates) + (((((this.defaultSelectKeyBoardMode * 31) + Arrays.hashCode(this.stringTitle)) * 31) + Arrays.hashCode(this.stringSummary)) * 31)) * 31);
        }

        public String toString() {
            String string = Arrays.toString(this.stringTitle);
            String string2 = Arrays.toString(this.stringSummary);
            String string3 = Arrays.toString(this.checkboxStates);
            String string4 = Arrays.toString(this.disableStatus);
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("KeyboardDialogConfig(stringTitle=", string, ", stringSummary=", string2, ", checkboxStates=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, string3, ", disableStatus=", string4, ", defaultSelectKeyBoardMode=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.defaultSelectKeyBoardMode, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.KeyboardShortcutsGuideExImpl$showDialog$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements DialogInterface.OnShowListener {
        public /* synthetic */ KeyboardShortcutsGuideExImpl this$0;

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            FrameLayout frameLayout;
            AlertDialog alertDialog = this.this$0.mBottomAlertDialog;
            View viewFindViewById = alertDialog != null ? alertDialog.findViewById(R.id.contentPanel) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.weight = 1.0f;
                }
                LinearLayoutCompat.LayoutParams layoutParams3 = layoutParams instanceof LinearLayoutCompat.LayoutParams ? (LinearLayoutCompat.LayoutParams) layoutParams : null;
                if (layoutParams3 != null) {
                    ((LinearLayout.LayoutParams) layoutParams3).weight = 1.0f;
                }
                viewFindViewById.setLayoutParams(layoutParams);
            }
            AlertDialog alertDialog2 = this.this$0.mBottomAlertDialog;
            if (alertDialog2 == null || (frameLayout = (FrameLayout) alertDialog2.findViewById(R.id.custom)) == null) {
                return;
            }
            frameLayout.setPadding(0, 0, 0, 0);
        }
    }

    public KeyboardShortcutsGuideExImpl(Context context, BroadcastDispatcher broadcastDispatcher, ConfigurationController configurationController) {
        this.context = context;
        this.broadcastDispatcher = broadcastDispatcher;
        this.configurationController = configurationController;
        KeyboardShortcutsGuideExImpl$configurationListener$1 keyboardShortcutsGuideExImpl$configurationListener$1 = new KeyboardShortcutsGuideExImpl$configurationListener$1();
        keyboardShortcutsGuideExImpl$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = keyboardShortcutsGuideExImpl$configurationListener$1;
        KeyboardShortcutsGuideExImpl$showDialog$1$1 keyboardShortcutsGuideExImpl$showDialog$1$1 = new KeyboardShortcutsGuideExImpl$showDialog$1$1(3);
        keyboardShortcutsGuideExImpl$showDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.singleChoiceListItemClickListener = keyboardShortcutsGuideExImpl$showDialog$1$1;
    }

    public static final void access$dismissAlertDialog(KeyboardShortcutsGuideExImpl keyboardShortcutsGuideExImpl) {
        int i = keyboardShortcutsGuideExImpl.selectKeyBoardMode;
        int i2 = keyboardShortcutsGuideExImpl.keyboardShortModel;
        AlertDialog alertDialog = keyboardShortcutsGuideExImpl.mBottomAlertDialog;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onclick sure selectKeyBoardMode:", i, i2, " ,keyboardShortModel:", " ,mBottomAlertDialog:");
        sbM.append(alertDialog);
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, sbM.toString(), null, 8);
        int i3 = keyboardShortcutsGuideExImpl.selectKeyBoardMode;
        if (i3 != keyboardShortcutsGuideExImpl.keyboardShortModel) {
            NavBarSettingsValueProxy.Companion.setKeyboardShortSelectedModel(keyboardShortcutsGuideExImpl.context, i3);
        }
        AlertDialog alertDialog2 = keyboardShortcutsGuideExImpl.mBottomAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
    }

    public static final void access$goToSetting(KeyboardShortcutsGuideExImpl keyboardShortcutsGuideExImpl) {
        try {
            Intent intent = new Intent(OPLUS_INTENT_HARD_KEYBOARD_SETTINGS);
            intent.setPackage("com.android.settings");
            intent.addFlags(335544320);
            Context context = keyboardShortcutsGuideExImpl.context;
            if (context != null) {
                context.startActivityAsUser(intent, UserHandle.CURRENT);
            }
        } catch (ActivityNotFoundException unused) {
            Log.e(TAG, "ActivityNotFoundException");
        }
        AlertDialog alertDialog = keyboardShortcutsGuideExImpl.mBottomAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public static final void access$onConfigChanged(KeyboardShortcutsGuideExImpl keyboardShortcutsGuideExImpl, Configuration configuration) throws Resources.NotFoundException {
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, " onConfigChanged", null, 8);
        Configuration configuration2 = keyboardShortcutsGuideExImpl.mLastConfiguration;
        int i = configuration2.uiMode & 48;
        int iUpdateFrom = configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration));
        if ((configuration.uiMode & 48) != i) {
            keyboardShortcutsGuideExImpl.reShowDialog();
        } else if ((iUpdateFrom & 1024) != 0) {
            keyboardShortcutsGuideExImpl.reShowDialog();
        }
    }

    public final void createPhoneAlertDialog(String str) throws Resources.NotFoundException {
        int i;
        KeyboardDialogConfig keyboardDialogConfig;
        View viewFindViewById;
        int i2;
        AlertDialog alertDialog = this.mBottomAlertDialog;
        int i3 = 1;
        if (alertDialog != null && alertDialog.isShowing()) {
            LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, "createPhoneAlertDialog isShow return", null, 8);
            return;
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(this.context);
        this.selectKeyBoardMode = this.keyboardShortModel;
        FeatureOption.INSTANCE.getClass();
        boolean zIsExpRegion = FeatureOption.isExpRegion();
        Context context = this.context;
        if (zIsExpRegion) {
            String[] strArr = {context.getString(R.string.shortcut_button_keyboard_android), this.context.getString(R.string.shortcut_button_keyboard_windows), this.context.getString(R.string.shortcut_button_keyboard_mac)};
            CharSequence[] charSequenceArr = {OplusKeyBoardUtils.getKeyboardGuideSpannableStringBuilder(this.context), OplusKeyBoardUtils.getKeyboardGuideSpannableStringBuilder(this.context), this.context.getString(R.string.shortcut_button_tips_mac)};
            boolean[] zArr = {false, false, false};
            boolean[] zArr2 = {false, false, false};
            int i4 = this.keyboardShortModel;
            if (i4 != 0) {
                if (i4 == 1) {
                    zArr[1] = true;
                    i2 = 1;
                } else if (i4 == 2) {
                    zArr[2] = true;
                    i2 = 2;
                }
                keyboardDialogConfig = new KeyboardDialogConfig(strArr, charSequenceArr, zArr, zArr2, i2);
            } else {
                zArr[0] = true;
            }
            i2 = 0;
            keyboardDialogConfig = new KeyboardDialogConfig(strArr, charSequenceArr, zArr, zArr2, i2);
        } else {
            String[] strArr2 = {context.getString(R.string.shortcut_button_keyboard_windows), this.context.getString(R.string.shortcut_button_keyboard_mac)};
            CharSequence[] charSequenceArr2 = {OplusKeyBoardUtils.getKeyboardGuideSpannableStringBuilder(this.context), this.context.getString(R.string.shortcut_button_tips_mac)};
            boolean[] zArr3 = {false, false};
            boolean[] zArr4 = {false, false};
            int i5 = this.keyboardShortModel;
            if (i5 != 1) {
                if (i5 == 2) {
                    zArr3[1] = true;
                }
                i = 1;
            } else {
                zArr3[0] = true;
                i = 0;
            }
            keyboardDialogConfig = new KeyboardDialogConfig(strArr2, charSequenceArr2, zArr3, zArr4, i);
        }
        ChoiceListAdapter choiceListAdapter = new ChoiceListAdapter(this.context, R.layout.coui_select_dialog_singlechoice, keyboardDialogConfig.getStringTitle(), keyboardDialogConfig.getStringSummary(), keyboardDialogConfig.getCheckboxStates(), keyboardDialogConfig.getDisableStatus(), false);
        Context context2 = this.context;
        String keyboardGuideStrMessage = OplusKeyBoardUtils.getKeyboardGuideStrMessage(str, this.keyboardShortModel, context2);
        int defaultSelectKeyBoardMode = keyboardDialogConfig.getDefaultSelectKeyBoardMode();
        DialogInterface.OnClickListener onClickListener = this.singleChoiceListItemClickListener;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context2, R.style.COUIAlertDialog_BottomAssignment);
        cOUIAlertDialogBuilder.setTitle((CharSequence) context2.getResources().getString(R.string.keyboard_shortcut_guide_switching));
        cOUIAlertDialogBuilder.setMessage((CharSequence) keyboardGuideStrMessage);
        cOUIAlertDialogBuilder.m8903setSingleChoiceItems((ListAdapter) choiceListAdapter, defaultSelectKeyBoardMode, onClickListener);
        String string = context2.getResources().getString(R.string.keyboard_shortcut_guide_sure);
        KeyboardShortcutsGuideExImpl$showDialog$1$1 keyboardShortcutsGuideExImpl$showDialog$1$1 = new KeyboardShortcutsGuideExImpl$showDialog$1$1(i3);
        keyboardShortcutsGuideExImpl$showDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setNegativeButton$1(string, keyboardShortcutsGuideExImpl$showDialog$1$1);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(false);
        this.mBottomAlertDialogBuilder = cOUIAlertDialogBuilder;
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        this.mBottomAlertDialog = alertDialogCreate;
        Window window = alertDialogCreate != null ? alertDialogCreate.getWindow() : null;
        if (window != null) {
            window.setType(2008);
        }
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(this.keyboardShortModel, defaultSelectKeyBoardMode, "show dialog  keyboardShortModel:", " ,defaultSelectKeyBoardMode:"), null, 8);
        AlertDialog alertDialog2 = this.mBottomAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.mBottomAlertDialogBuilder;
        if (cOUIAlertDialogBuilder2 != null) {
            cOUIAlertDialogBuilder2.updateViewAfterShown();
        }
        AlertDialog alertDialog3 = this.mBottomAlertDialog;
        if (alertDialog3 == null || (viewFindViewById = alertDialog3.findViewById(R.id.contentPanel)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx
    public final void dismissKeyboardShortcutsGuideForTablet() {
        AlertDialog alertDialog = this.mBottomAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.mBottomAlertDialog = null;
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsGuideEx
    public final void initialize() {
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, "init phone", null, 8);
        this.mLastConfiguration = new Configuration();
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, new BroadcastReceiver() { // from class: com.oplus.systemui.keyboardshortcuts.KeyboardShortcutsGuideExImpl.initialize.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) throws Resources.NotFoundException {
                KeyboardShortcutsGuideExImpl.this.mCurrentKey = intent.getStringExtra(OplusKeyBoardUtils.CURRENT_KEY);
                int intExtra = intent.getIntExtra(OplusKeyBoardUtils.SOURCE, -1);
                KeyboardShortcutsGuideExImpl.this.keyboardShortModel = NavBarSettingsValueProxy.Companion.getKeyboardShortModel(context);
                String str = KeyboardShortcutsGuideExImpl.this.mCurrentKey;
                int i = KeyboardShortcutsGuideExImpl.this.keyboardShortModel;
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(intExtra, " onReceive  Broadcast OPLUS_ACTION_SHOW_KEYBOARD_SHORTCUTS  mCurrentKey:", str, " ,source:", " ,keyboardShortModel:");
                sbM4621m.append(i);
                LogUtil.i$default(LogUtil.TAG_KEYBOARD, KeyboardShortcutsGuideExImpl.TAG, sbM4621m.toString(), null, 8);
                KeyboardShortcutsGuideExImpl keyboardShortcutsGuideExImpl = KeyboardShortcutsGuideExImpl.this;
                int i2 = keyboardShortcutsGuideExImpl.keyboardShortModel;
                if (i2 == -1) {
                    keyboardShortcutsGuideExImpl.showDialog();
                } else if (i2 == 2) {
                    LogUtil.i$default(LogUtil.TAG_KEYBOARD, KeyboardShortcutsGuideExImpl.TAG, "current is mac  return ", null, 8);
                } else {
                    keyboardShortcutsGuideExImpl.createPhoneAlertDialog(keyboardShortcutsGuideExImpl.mCurrentKey);
                }
            }
        }, new IntentFilter(OPLUS_ACTION_SHOW_KEYBOARD_SHORTCUTS), null, UserHandle.ALL, 0, 48);
        ConfigurationController configurationController = this.configurationController;
        if (configurationController != null) {
            configurationController.addCallback(this.configurationListener);
        }
    }

    public final void reShowDialog() throws Resources.NotFoundException {
        AlertDialog alertDialog = this.mBottomAlertDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        dismissKeyboardShortcutsGuideForTablet();
        if (NavBarSettingsValueProxy.Companion.getKeyboardShortModel(this.context) == -1) {
            showDialog();
        } else {
            createPhoneAlertDialog(this.mCurrentKey);
        }
    }

    public final void showDialog() throws Resources.NotFoundException {
        AlertDialog alertDialog = this.mBottomAlertDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, "showDialog isShow return", null, 8);
            return;
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(this.context);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.oplus_keyboard_shortcuts_phone_guide_page, (ViewGroup) null);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.context);
        cOUIAlertDialogBuilder.setView(viewInflate);
        String string = cOUIAlertDialogBuilder.getContext().getResources().getString(R.string.got_it);
        KeyboardShortcutsGuideExImpl$showDialog$1$1 keyboardShortcutsGuideExImpl$showDialog$1$1 = new KeyboardShortcutsGuideExImpl$showDialog$1$1(0);
        keyboardShortcutsGuideExImpl$showDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8902setPositiveButton((CharSequence) string, (DialogInterface.OnClickListener) keyboardShortcutsGuideExImpl$showDialog$1$1);
        String string2 = cOUIAlertDialogBuilder.getContext().getResources().getString(R.string.goto_settings);
        KeyboardShortcutsGuideExImpl$showDialog$1$1 keyboardShortcutsGuideExImpl$showDialog$1$12 = new KeyboardShortcutsGuideExImpl$showDialog$1$1(2);
        keyboardShortcutsGuideExImpl$showDialog$1$12.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setNegativeButton$1(string2, keyboardShortcutsGuideExImpl$showDialog$1$12);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(false);
        this.mBottomAlertDialogBuilder = cOUIAlertDialogBuilder;
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        this.mBottomAlertDialog = alertDialogCreate;
        Window window = alertDialogCreate != null ? alertDialogCreate.getWindow() : null;
        if (window != null) {
            window.setType(2008);
        }
        AlertDialog alertDialog2 = this.mBottomAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.mBottomAlertDialogBuilder;
        if (cOUIAlertDialogBuilder2 != null) {
            cOUIAlertDialogBuilder2.updateViewAfterShown();
        }
        AlertDialog alertDialog3 = this.mBottomAlertDialog;
        if (alertDialog3 != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            alertDialog3.setOnShowListener(anonymousClass2);
        }
    }
}
