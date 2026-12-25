package com.oplus.systemui.keyboardshortcuts;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplus.systemui.keyboardshortcuts.view.OplusQuickKeyModeSwitchContainerFragment;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import src.com.oplus.systemui.keyboardshortcuts.guidedialog.OplusKeyboardGuideManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyBoardGuideTransparentActivity extends AppCompatActivity {
    public static final Companion Companion = new Companion();
    private static final String KEYBOARD_SHORT_DIALOG = "keyboard_shortcut_dialog";
    private static final String TAG = "OplusKeyBoardGuideTransparentActivity";
    private OplusQuickKeyModeSwitchContainerFragment containerFragment;
    private COUIBottomSheetDialogFragment dialogContainerFragment;
    public boolean isConfigChanged;
    private String mCurrentKey;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.OplusKeyBoardGuideTransparentActivity$onCreate$3, reason: invalid class name */
    public final class AnonymousClass3 implements COUIBottomSheetDialogFragment.OnDismissListener {
        public /* synthetic */ OplusKeyBoardGuideTransparentActivity this$0;

        @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment.OnDismissListener
        public final void onDismiss() {
            OplusKeyBoardGuideTransparentActivity oplusKeyBoardGuideTransparentActivity = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m(" dialog dismiss, isConfigChanged = ", "OplusKeyBoardGuideTransparentActivity-->", "SystemUi--KeyBoard", oplusKeyBoardGuideTransparentActivity.isConfigChanged);
            }
            if (!oplusKeyBoardGuideTransparentActivity.isConfigChanged) {
                oplusKeyBoardGuideTransparentActivity.finish();
            } else {
                oplusKeyBoardGuideTransparentActivity.showPanel();
                oplusKeyBoardGuideTransparentActivity.isConfigChanged = false;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws PackageManager.NameNotFoundException {
        super.onConfigurationChanged(configuration);
        this.isConfigChanged = true;
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, "onConfigurationChanged ", null, 8);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        showPanel();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        OplusKeyboardGuideManager.INSTANCE.setTransparentActivity(this);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        Intent intent = getIntent();
        this.mCurrentKey = intent != null ? intent.getStringExtra(OplusKeyBoardUtils.CURRENT_KEY) : null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(" onCreate mCurrentKey：", this.mCurrentKey, "OplusKeyBoardGuideTransparentActivity-->", "SystemUi--KeyBoard");
        }
        this.dialogContainerFragment = new COUIBottomSheetDialogFragment();
        OplusQuickKeyModeSwitchContainerFragment oplusQuickKeyModeSwitchContainerFragment = new OplusQuickKeyModeSwitchContainerFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString(OplusKeyBoardUtils.CURRENT_KEY, this.mCurrentKey);
        oplusQuickKeyModeSwitchContainerFragment.setArguments(bundle2);
        this.containerFragment = oplusQuickKeyModeSwitchContainerFragment;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIBottomSheetDialogFragment.setOnDismissListener(anonymousClass3);
        }
        if (bundle == null) {
            showPanel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.dialogContainerFragment = null;
        this.containerFragment = null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusKeyBoardGuideTransparentActivity-->onDestroy");
        }
        OplusKeyboardGuideManager.INSTANCE.getClass();
        OplusKeyboardGuideManager.clearReference();
        super.onDestroy();
    }

    public final void safeFinish() {
        this.isConfigChanged = false;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    public final void showPanel() {
        if (isFinishing() || isDestroyed()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                Log.d("SystemUi--KeyBoard", "OplusKeyBoardGuideTransparentActivity-->isFinishing or isDestroyed return");
                return;
            }
            return;
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.setMainPanelFragment(this.containerFragment);
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment2 != null) {
            cOUIBottomSheetDialogFragment2.setGlobalDrag(false);
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment3 != null) {
            cOUIBottomSheetDialogFragment3.setDraggable(false);
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment4 = this.dialogContainerFragment;
        if (cOUIBottomSheetDialogFragment4 != null) {
            cOUIBottomSheetDialogFragment4.show(getSupportFragmentManager(), KEYBOARD_SHORT_DIALOG);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusKeyBoardGuideTransparentActivity-->showPanel");
        }
    }
}
