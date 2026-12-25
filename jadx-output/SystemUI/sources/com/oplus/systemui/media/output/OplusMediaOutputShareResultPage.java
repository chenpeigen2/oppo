package com.oplus.systemui.media.output;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputShareResultPage extends OplusMediaOutputPage implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaOutputShareResultPage";
    public final ConfigurationController configurationController;
    private View contentView;
    private NestedScrollView nestedScrollView;
    private View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMediaOutputShareResultPage(Context context, OplusMediaOutputPageController oplusMediaOutputPageController, OutputAudioSharingInteractor outputAudioSharingInteractor) {
        super(context, oplusMediaOutputPageController, outputAudioSharingInteractor);
        this.configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() {
        View viewInflate = this.view;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.btconnect_result_page, (ViewGroup) null);
            this.view = viewInflate;
            this.nestedScrollView = (NestedScrollView) viewInflate.findViewById(R.id.ns_result);
            View viewInflate2 = LayoutInflater.from(viewInflate.getContext()).inflate(R.layout.btconnect_result_page_content, (ViewGroup) null);
            this.contentView = viewInflate2;
            NestedScrollView nestedScrollView = this.nestedScrollView;
            if (nestedScrollView != null) {
                nestedScrollView.addView(viewInflate2, new ViewGroup.LayoutParams(-1, -2));
            }
            OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout = (OplusMediaOutputBottomLayout) viewInflate.findViewById(R.id.bottom_lay);
            String string = viewInflate.getContext().getString(R.string.qs_audio_share_action_got_it);
            OplusMediaOutputShareResultPage$getView$1$1 oplusMediaOutputShareResultPage$getView$1$1 = new OplusMediaOutputShareResultPage$getView$1$1();
            oplusMediaOutputShareResultPage$getView$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusMediaOutputBottomLayout.setRightButton(string, oplusMediaOutputShareResultPage$getView$1$1);
        }
        return viewInflate;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        NestedScrollView nestedScrollView = this.nestedScrollView;
        if (nestedScrollView != null) {
            nestedScrollView.removeAllViews();
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.btconnect_result_page_content, (ViewGroup) null);
            this.contentView = viewInflate;
            NestedScrollView nestedScrollView2 = this.nestedScrollView;
            if (nestedScrollView2 != null) {
                nestedScrollView2.addView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            }
        }
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onDismiss() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputShareResultPage-->onDismiss");
        }
        this.configurationController.removeCallback(this);
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onShow() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputShareResultPage-->onShow");
        }
        this.configurationController.addCallback(this);
    }
}
