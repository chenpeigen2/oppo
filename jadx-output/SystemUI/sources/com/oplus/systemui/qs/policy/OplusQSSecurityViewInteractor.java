package com.oplus.systemui.qs.policy;

import android.content.Context;
import android.os.Handler;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.security.SecurityReposityExKt;
import com.android.systemui.security.SecurityViewInteractor;
import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.SecurityController;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSSecurityViewInteractor implements SecurityViewInteractor {
    public static final Companion Companion = new Companion();
    private static final SecurityModel EMPTY_MODEL = new SecurityModel(false, false, false, false, null, null, false, false, null, null, false, false, false, null);
    private static final String TAG = "OplusQSSecurityViewInteractor";
    private final ActivityStarter activityStarter;
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private volatile AlertDialog dialog;
    public boolean lastPublishedShowSecurity;
    private final Handler mainHandler;
    private final PanelInteractor panelInteractor;
    private volatile SecurityModel pendingSecurityModel;
    private final SecurityController securityController;
    private final StateFlow securityModel;
    private final ShadeInteractor shadeInteractor;
    private final Runnable showDialogRunnable;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusQSSecurityViewInteractor(Context context, ShadeInteractor shadeInteractor, SecurityController securityController, CoroutineDispatcher coroutineDispatcher, UserTracker userTracker, ActivityStarter activityStarter, PanelInteractor panelInteractor, CoroutineScope coroutineScope, Handler handler) {
        this.context = context;
        this.shadeInteractor = shadeInteractor;
        this.securityController = securityController;
        this.bgDispatcher = coroutineDispatcher;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.panelInteractor = panelInteractor;
        this.mainHandler = handler;
        OplusQSSecurityViewInteractor$dismissDialog$1 oplusQSSecurityViewInteractor$dismissDialog$1 = new OplusQSSecurityViewInteractor$dismissDialog$1(1);
        oplusQSSecurityViewInteractor$dismissDialog$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showDialogRunnable = oplusQSSecurityViewInteractor$dismissDialog$1;
        StateFlow stateFlowIsAnyExpanded = shadeInteractor.isAnyExpanded();
        OplusQSSecurityViewInteractor$special$$inlined$filter$1 oplusQSSecurityViewInteractor$special$$inlined$filter$1 = new OplusQSSecurityViewInteractor$special$$inlined$filter$1();
        oplusQSSecurityViewInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlowIsAnyExpanded;
        VarHandle.storeStoreFence();
        this.securityModel = FlowKt.stateIn(FlowKt.mapLatest(oplusQSSecurityViewInteractor$special$$inlined$filter$1, new OplusQSSecurityViewInteractor$securityModel$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), EMPTY_MODEL);
    }

    public static final void access$createFooterDialog(OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor, SecurityModel securityModel) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSSecurityViewInteractor-->".concat(String.valueOf(securityModel)));
        }
        oplusQSSecurityViewInteractor.pendingSecurityModel = securityModel;
        oplusQSSecurityViewInteractor.mainHandler.removeCallbacks(oplusQSSecurityViewInteractor.showDialogRunnable);
        oplusQSSecurityViewInteractor.mainHandler.post(oplusQSSecurityViewInteractor.showDialogRunnable);
    }

    public static final void access$dismissDialog(OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor) {
        Handler handler = oplusQSSecurityViewInteractor.mainHandler;
        OplusQSSecurityViewInteractor$dismissDialog$1 oplusQSSecurityViewInteractor$dismissDialog$1 = new OplusQSSecurityViewInteractor$dismissDialog$1(0);
        oplusQSSecurityViewInteractor$dismissDialog$1.this$0 = oplusQSSecurityViewInteractor;
        VarHandle.storeStoreFence();
        handler.post(oplusQSSecurityViewInteractor$dismissDialog$1);
    }

    public static final View access$getDialogMessageView(OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor, SecurityModel securityModel) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(oplusQSSecurityViewInteractor.context, R.style.AlertTheme);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(R.layout.quick_settings_footer_dialog, (ViewGroup) null, false);
        CharSequence charSequenceManagementMessage = SecurityReposityExKt.managementMessage(securityModel, oplusQSSecurityViewInteractor.context);
        if (charSequenceManagementMessage == null) {
            View viewFindViewById4 = viewInflate.findViewById(R.id.device_management_disclosures);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
        } else {
            View viewFindViewById5 = viewInflate.findViewById(R.id.device_management_disclosures);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.device_management_warning);
            if (textView != null) {
                textView.setText(charSequenceManagementMessage);
            }
        }
        CharSequence charSequenceCaCertsMessage = SecurityReposityExKt.caCertsMessage(securityModel, oplusQSSecurityViewInteractor.context);
        if (charSequenceCaCertsMessage == null) {
            View viewFindViewById6 = viewInflate.findViewById(R.id.ca_certs_disclosures);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
        } else {
            View viewFindViewById7 = viewInflate.findViewById(R.id.ca_certs_disclosures);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.ca_certs_warning);
            if (textView2 != null) {
                textView2.setText(charSequenceCaCertsMessage);
            }
            if (textView2 != null) {
                textView2.setMovementMethod(new LinkMovementMethod());
            }
        }
        CharSequence charSequenceNetworkLoggingMessage = SecurityReposityExKt.networkLoggingMessage(securityModel, oplusQSSecurityViewInteractor.context);
        if (charSequenceNetworkLoggingMessage == null) {
            View viewFindViewById8 = viewInflate.findViewById(R.id.network_logging_disclosures);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(8);
            }
        } else {
            View viewFindViewById9 = viewInflate.findViewById(R.id.network_logging_disclosures);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.network_logging_warning);
            if (textView3 != null) {
                textView3.setText(charSequenceNetworkLoggingMessage);
            }
        }
        CharSequence charSequenceVpnMessage = SecurityReposityExKt.vpnMessage(securityModel, oplusQSSecurityViewInteractor.context);
        if (charSequenceVpnMessage == null) {
            View viewFindViewById10 = viewInflate.findViewById(R.id.vpn_disclosures);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(8);
            }
        } else {
            View viewFindViewById11 = viewInflate.findViewById(R.id.vpn_disclosures);
            if (viewFindViewById11 != null) {
                viewFindViewById11.setVisibility(0);
            }
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.vpn_warning);
            if (textView4 != null) {
                textView4.setText(charSequenceVpnMessage);
            }
            if (textView4 != null) {
                textView4.setMovementMethod(new LinkMovementMethod());
            }
        }
        boolean z = charSequenceManagementMessage != null;
        int i = charSequenceCaCertsMessage != null ? 1 : 0;
        boolean z2 = charSequenceNetworkLoggingMessage != null;
        boolean z3 = charSequenceVpnMessage != null;
        if (!z) {
            int i2 = z2 ? i + 1 : i;
            if (z3) {
                i2++;
            }
            if (i2 == 1) {
                if (i != 0 && (viewFindViewById3 = viewInflate.findViewById(R.id.ca_certs_subtitle)) != null) {
                    viewFindViewById3.setVisibility(8);
                }
                if (z2 && (viewFindViewById2 = viewInflate.findViewById(R.id.network_logging_subtitle)) != null) {
                    viewFindViewById2.setVisibility(8);
                }
                if (z3 && (viewFindViewById = viewInflate.findViewById(R.id.vpn_subtitle)) != null) {
                    viewFindViewById.setVisibility(8);
                }
            }
        }
        return viewInflate;
    }

    public final StateFlow getSecurityModel() {
        return this.securityModel;
    }

    @Override // com.android.systemui.security.SecurityViewInteractor
    public final void showSecurityDialog() {
        Handler handler = this.mainHandler;
        OplusQSSecurityViewInteractor$dismissDialog$1 oplusQSSecurityViewInteractor$dismissDialog$1 = new OplusQSSecurityViewInteractor$dismissDialog$1(2);
        oplusQSSecurityViewInteractor$dismissDialog$1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusQSSecurityViewInteractor$dismissDialog$1);
    }
}
