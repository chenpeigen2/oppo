package com.oplus.systemui.keyboardshortcuts.view;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplus.systemui.keyboardshortcuts.view.OplusQuickKeyModeSwitchFragment;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickKeyModeSwitchContainerFragment extends COUIPanelFragment implements OplusQuickKeyModeSwitchFragment.OnPrefClickListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQuickKeyModeSwitchContainerFragment";
    private String mCurrentKey;
    private AppCompatTextView tipTextView;
    private int selectKeyBoardMode = -1;
    private int keyboardShortModel = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.view.OplusQuickKeyModeSwitchContainerFragment$onCreateView$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ OplusQuickKeyModeSwitchContainerFragment this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                Log.d("SystemUi--KeyBoard", "OplusQuickKeyModeSwitchContainerFragment-->shortcutsContentTextView OnClick");
            }
            OplusQuickKeyModeSwitchContainerFragment.access$dismissPanel(this.this$0);
        }
    }

    public static final void access$dismissPanel(OplusQuickKeyModeSwitchContainerFragment oplusQuickKeyModeSwitchContainerFragment) {
        LogUtil.i$default(LogUtil.TAG_KEYBOARD, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(oplusQuickKeyModeSwitchContainerFragment.selectKeyBoardMode, oplusQuickKeyModeSwitchContainerFragment.keyboardShortModel, "dismissPanel sure selectKeyBoardMode:", " ,keyboardShortModel:"), null, 8);
        if (oplusQuickKeyModeSwitchContainerFragment.selectKeyBoardMode != oplusQuickKeyModeSwitchContainerFragment.keyboardShortModel) {
            NavBarSettingsValueProxy.Companion.setKeyboardShortSelectedModel(oplusQuickKeyModeSwitchContainerFragment.requireContext(), oplusQuickKeyModeSwitchContainerFragment.selectKeyBoardMode);
        }
        Fragment parentFragment = oplusQuickKeyModeSwitchContainerFragment.getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mCurrentKey = arguments != null ? arguments.getString(OplusKeyBoardUtils.CURRENT_KEY) : null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(" onCreate mCurrentKey：", this.mCurrentKey, "OplusQuickKeyModeSwitchContainerFragment-->", "SystemUi--KeyBoard");
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        this.mCurrentKey = arguments != null ? arguments.getString(OplusKeyBoardUtils.CURRENT_KEY) : null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(" onCreate onCreateView：", this.mCurrentKey, "OplusQuickKeyModeSwitchContainerFragment-->", "SystemUi--KeyBoard");
        }
        int keyboardShortModel = NavBarSettingsValueProxy.Companion.getKeyboardShortModel(requireContext());
        this.keyboardShortModel = keyboardShortModel;
        this.selectKeyBoardMode = keyboardShortModel;
        OplusQuickKeyModeSwitchFragment oplusQuickKeyModeSwitchFragment = new OplusQuickKeyModeSwitchFragment();
        View viewInflate = layoutInflater.inflate(R.layout.oplus_keyboard_shortcuts_tablet_switch_guide_page, viewGroup, false);
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
        backStackRecord.replace(R.id.quick_key_mode_switch_container, oplusQuickKeyModeSwitchFragment, null);
        backStackRecord.commit();
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(R.id.guide_tips_view);
        this.tipTextView = appCompatTextView;
        (appCompatTextView != null ? appCompatTextView : null).setText(OplusKeyBoardUtils.getKeyboardGuideStrMessage(this.mCurrentKey, this.keyboardShortModel, requireContext()));
        oplusQuickKeyModeSwitchFragment.setPrefClickListener(this);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewInflate.findViewById(R.id.guide_got_it);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        appCompatTextView2.setOnClickListener(anonymousClass2);
        return viewInflate;
    }

    public final void onPrefClicked(int i) {
        this.selectKeyBoardMode = i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "select key = ", "OplusQuickKeyModeSwitchContainerFragment-->", "SystemUi--KeyBoard");
        }
    }
}
