package com.oplus.systemui.qs.impl;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.external.TileData;
import com.android.systemui.qs.external.TileServiceRequestController;
import com.android.systemui.qs.tile.OplusTileServiceRequestControllerEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.systemui.qs.tileimpl.OplusQSIconViewImpl;
import com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTileServiceRequestControllerExImpl extends OplusTileServiceRequestControllerEx {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.impl.OplusTileServiceRequestControllerExImpl$createTileRequestDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TileServiceRequestController.SingleShotConsumer $dialogResponse;

        @Override // java.lang.Runnable
        public final void run() {
            this.$dialogResponse.accept(new TileServiceRequestController.TileRequestResponse.NegativeTileRequestResponse(3));
        }
    }

    @Override // com.android.systemui.qs.tile.OplusTileServiceRequestControllerEx
    public Dialog createTileRequestDialog(Context context, TileData tileData, TileServiceRequestController.SingleShotConsumer singleShotConsumer, Function2 function2) {
        Drawable drawableLoadDrawable;
        OplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1 oplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1 = new OplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1();
        oplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1.$dialogResponse = singleShotConsumer;
        VarHandle.storeStoreFence();
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(context)).setTitle((CharSequence) context.getString(R.string.qs_tile_request_dialog_text, tileData.getAppName()));
        OplusQSTileViewImpl oplusQSTileViewImpl = new OplusQSTileViewImpl(context, new OplusQSIconViewImpl(context), true);
        oplusQSTileViewImpl.setGravity(49);
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.label = tileData.getLabel();
        booleanState.handlesLongClick = false;
        Icon icon = tileData.getIcon();
        booleanState.icon = (icon == null || (drawableLoadDrawable = icon.loadDrawable(context)) == null) ? QSTileImpl.ResourceIcon.get(R.drawable.android) : new QSTileImpl.DrawableIcon(drawableLoadDrawable);
        oplusQSTileViewImpl.onStateChanged(booleanState);
        OplusTileServiceRequestControllerExImpl$createTileView$1 oplusTileServiceRequestControllerExImpl$createTileView$1 = new OplusTileServiceRequestControllerExImpl$createTileView$1();
        oplusTileServiceRequestControllerExImpl$createTileView$1.$tile = oplusQSTileViewImpl;
        oplusTileServiceRequestControllerExImpl$createTileView$1.$context = context;
        VarHandle.storeStoreFence();
        oplusQSTileViewImpl.post(oplusTileServiceRequestControllerExImpl$createTileView$1);
        AlertDialog alertDialogCreate = title.setView(oplusQSTileViewImpl).setPositiveButton(R.string.qs_tile_request_dialog_add, oplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1).setNegativeButton(R.string.qs_tile_request_dialog_not_add, oplusTileServiceRequestControllerExImpl$createTileRequestDialog$dialogClickListener$1).create();
        if (alertDialogCreate.getWindow() == null) {
            return super.createTileRequestDialog(context, tileData, singleShotConsumer, function2);
        }
        SystemUIDialog.setWindowOnTop(alertDialogCreate, ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing);
        SystemUIDialog.setShowForAllUsers(alertDialogCreate, true);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$dialogResponse = singleShotConsumer;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(alertDialogCreate, anonymousClass1);
        return alertDialogCreate;
    }
}
