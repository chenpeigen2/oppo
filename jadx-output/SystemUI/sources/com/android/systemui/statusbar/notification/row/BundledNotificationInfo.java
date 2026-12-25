package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundledNotificationInfo extends NotificationInfo {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BundledNotificationInfo";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BundledNotificationInfo$bindInlineControls$1, reason: invalid class name */
    public final class AnonymousClass1 implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ BundledNotificationInfo this$0;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            ((TextView) this.this$0.findViewById(R.id.done)).setText(z != this.$enabled ? R.string.inline_ok_button : R.string.inline_done_button);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BundledNotificationInfo$bindInlineControls$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ TextView $done;
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ MaterialSwitch $toggle;
        public /* synthetic */ BundledNotificationInfo this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                if (this.$enabled && !this.$toggle.isChecked()) {
                    this.this$0.mEntryAdapter.onBundleDisabledForApp();
                }
                BundledNotificationInfo bundledNotificationInfo = this.this$0;
                bundledNotificationInfo.mINotificationManager.setAdjustmentSupportedForPackage(bundledNotificationInfo.mSbn.getNormalizedUserId(), "key_type", this.this$0.mSbn.getPackageName(), this.$toggle.isChecked());
                this.this$0.mOnDismissSettings.onClick(this.$done);
            } catch (RemoteException e) {
                Status$$ExternalSyntheticBUOutline0.m(e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BundledNotificationInfo$bindInlineControls$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnClickListener {
        public /* synthetic */ MaterialSwitch $toggle;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$toggle.performClick();
        }
    }

    public BundledNotificationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo
    public final void bindInlineControls() {
        NotificationChannel notificationChannel = this.mINotificationManager.getNotificationChannel(((LinearLayout) this).mContext.getPackageName(), this.mSbn.getNormalizedUserId(), this.mSbn.getPackageName(), this.mSbn.getNotification().getChannelId());
        boolean zIsAdjustmentSupportedForPackage = this.mINotificationManager.isAdjustmentSupportedForPackage(this.mSbn.getNormalizedUserId(), "key_type", this.mSbn.getPackageName());
        MaterialSwitch materialSwitch = (MaterialSwitch) findViewById(R.id.feature_toggle);
        materialSwitch.setChecked(zIsAdjustmentSupportedForPackage);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$enabled = zIsAdjustmentSupportedForPackage;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch.setOnCheckedChangeListener(anonymousClass1);
        TextView textView = (TextView) findViewById(R.id.done);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$enabled = zIsAdjustmentSupportedForPackage;
        anonymousClass2.$toggle = materialSwitch;
        anonymousClass2.this$0 = this;
        anonymousClass2.$done = textView;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass2);
        textView.setText(zIsAdjustmentSupportedForPackage ? R.string.inline_done_button : R.string.inline_ok_button);
        textView.setAccessibilityDelegate(this.mGutsContainer.getAccessibilityDelegate());
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.classification_toggle);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$toggle = materialSwitch;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(anonymousClass3);
        ((TextView) findViewById(R.id.feature_summary)).setText(getResources().getString(R.string.notification_guts_bundle_summary, this.mAppName));
        View viewFindViewById = findViewById(R.id.turn_off_notifications);
        NotificationInfo$$ExternalSyntheticLambda6 notificationInfo$$ExternalSyntheticLambda6 = new NotificationInfo$$ExternalSyntheticLambda6(0);
        notificationInfo$$ExternalSyntheticLambda6.f$0 = this;
        notificationInfo$$ExternalSyntheticLambda6.f$1 = notificationChannel;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(notificationInfo$$ExternalSyntheticLambda6);
        viewFindViewById.setVisibility(viewFindViewById.hasOnClickListeners() ? 0 : 8);
        View viewFindViewById2 = findViewById(R.id.inline_dismiss);
        viewFindViewById2.setOnClickListener(this.mOnCloseClickListener);
        viewFindViewById2.setVisibility((viewFindViewById2.hasOnClickListeners() && this.mIsDismissable) ? 0 : 8);
    }
}
