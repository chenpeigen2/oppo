package com.oplus.systemui.media.output;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.media.output.data.BluetoothWrapper;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputConnectPage extends OplusMediaOutputPage implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaOutputConnectPage";
    public final ConfigurationController configurationController;
    private final BluetoothWrapper device;
    private ImageView imageView;
    private final OplusMediaOutputConnectPage$sharingCallback$1 sharingCallback;
    private View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMediaOutputConnectPage(Context context, OplusMediaOutputPageController oplusMediaOutputPageController, OutputAudioSharingInteractor outputAudioSharingInteractor, BluetoothWrapper bluetoothWrapper) {
        super(context, oplusMediaOutputPageController, outputAudioSharingInteractor);
        this.device = bluetoothWrapper;
        OplusMediaOutputConnectPage$sharingCallback$1 oplusMediaOutputConnectPage$sharingCallback$1 = new OplusMediaOutputConnectPage$sharingCallback$1();
        oplusMediaOutputConnectPage$sharingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sharingCallback = oplusMediaOutputConnectPage$sharingCallback$1;
        this.configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.btconnect_page, (ViewGroup) null);
        this.view = viewInflate;
        this.imageView = (ImageView) viewInflate.findViewById(R.id.img);
        return viewInflate;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        ImageView imageView = this.imageView;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_bt_connect_page_width);
            layoutParams.height = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_bt_connect_page_height);
            imageView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onDismiss() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputConnectPage-->onDismiss");
        }
        getAudioSharingInteractor().clearSharingCallback(this.sharingCallback);
        this.configurationController.removeCallback(this);
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onShow() {
        TextView textView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputConnectPage-->onShow");
        }
        this.configurationController.addCallback(this);
        View view = this.view;
        if (view != null && (textView = (TextView) view.findViewById(R.id.title)) != null) {
            textView.setText(this.device.getName());
        }
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.device.getIcon());
        }
        getAudioSharingInteractor().startSharing(this.device.getDevice(), this.sharingCallback);
    }
}
