package com.android.systemui.mediaprojection.permission;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseMediaProjectionPermissionDialogDelegate implements SystemUIDialog.Delegate {
    private final String appName;
    public TextView cancelButton;
    public BaseMediaProjectionPermissionContentManager contentManager;
    private final Context context;
    public final int defaultSelectedMode;
    public SystemUIDialog dialog;
    private final Integer dialogIconDrawable;
    private final Integer dialogIconTint;
    public TextView dialogTitle;
    public final int hostUid;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    private final List<ScreenShareOption> screenShareOptions;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    public /* synthetic */ BaseMediaProjectionPermissionDialogDelegate(Context context, List list, String str, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, Integer num, SystemUIDialog.Factory factory) {
        this(context, list, str, i, mediaProjectionMetricsLogger, num, null, ((ScreenShareOption) CollectionsKt___CollectionsKt.first(list)).getMode(), factory);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    public BaseMediaProjectionPermissionContentManager createContentManager() {
        return new BaseMediaProjectionPermissionContentManager(this.screenShareOptions, this.appName, this.hostUid, this.mediaProjectionMetricsLogger, this.defaultSelectedMode);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        return this.systemUIDialogFactory.create(this.context, this);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    public final BaseMediaProjectionPermissionContentManager getContentManager() {
        BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = this.contentManager;
        if (baseMediaProjectionPermissionContentManager != null) {
            return baseMediaProjectionPermissionContentManager;
        }
        return null;
    }

    public final int getDefaultSelectedMode() {
        return this.defaultSelectedMode;
    }

    public final SystemUIDialog getDialog() {
        SystemUIDialog systemUIDialog = this.dialog;
        if (systemUIDialog != null) {
            return systemUIDialog;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    public final ScreenShareOption getSelectedScreenShareOption() {
        return getContentManager().getSelectedScreenShareOption();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        setDialog(systemUIDialog);
        Window window = systemUIDialog.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
        }
        Window window2 = systemUIDialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        systemUIDialog.setContentView(R.layout.screen_share_dialog);
        this.dialogTitle = (TextView) systemUIDialog.requireViewById(R.id.screen_share_dialog_title);
        this.cancelButton = (TextView) systemUIDialog.requireViewById(android.R.id.button2);
        ImageView imageView = (ImageView) getDialog().requireViewById(R.id.screen_share_dialog_icon);
        if (this.dialogIconTint != null) {
            imageView.setColorFilter(getDialog().getContext().getColor(this.dialogIconTint.intValue()));
        }
        if (this.dialogIconDrawable != null) {
            imageView.setImageDrawable(getDialog().getContext().getDrawable(this.dialogIconDrawable.intValue()));
        }
        if (this.contentManager == null) {
            setContentManager(createContentManager());
        }
        getContentManager().bind(systemUIDialog.requireViewById(R.id.screen_share_permission_dialog));
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStop(SystemUIDialog systemUIDialog) {
        getContentManager().unbind();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    public final void setCancelButtonOnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.cancelButton;
        if (textView == null) {
            textView = null;
        }
        textView.setOnClickListener(onClickListener);
    }

    public final void setContentManager(BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager) {
        this.contentManager = baseMediaProjectionPermissionContentManager;
    }

    public final void setDialog(SystemUIDialog systemUIDialog) {
        this.dialog = systemUIDialog;
    }

    public final void setDialogTitle(int i) {
        String string = getDialog().getContext().getString(i, this.appName);
        TextView textView = this.dialogTitle;
        if (textView == null) {
            textView = null;
        }
        textView.setText(string);
    }

    public final void setStartButtonOnClickListener(View.OnClickListener onClickListener) {
        getContentManager().setStartButtonOnClickListener(onClickListener);
    }

    public BaseMediaProjectionPermissionDialogDelegate(Context context, List<ScreenShareOption> list, String str, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, Integer num, Integer num2, int i2, SystemUIDialog.Factory factory) {
        this.context = context;
        this.screenShareOptions = list;
        this.appName = str;
        this.hostUid = i;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.dialogIconDrawable = num;
        this.dialogIconTint = num2;
        this.defaultSelectedMode = i2;
        this.systemUIDialogFactory = factory;
    }
}
