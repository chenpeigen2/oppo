package com.oplus.systemui.qs.user;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.qs.tiles.UserDetailView;
import com.oplus.systemui.qs.user.separate.OplusSeparateQSUserDetailView;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusUserDetailAdapter implements DetailAdapter {
    public final Intent USER_SETTINGS_INTENT = new Intent("android.settings.USER_SETTINGS");
    public final Context mContext;
    public final OplusSeparateNotificationAndQSState mOplusSeparateNotificationAndQSState;
    public final Provider mUserDetailViewAdapterProvider;

    public OplusUserDetailAdapter(Context context, Provider provider, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        this.mContext = context;
        this.mUserDetailViewAdapterProvider = provider;
        this.mOplusSeparateNotificationAndQSState = oplusSeparateNotificationAndQSState;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
        boolean zBooleanValue = ((Boolean) this.mOplusSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
        Provider provider = this.mUserDetailViewAdapterProvider;
        if (zBooleanValue) {
            OplusSeparateQSUserDetailView oplusSeparateQSUserDetailViewInflate = OplusSeparateQSUserDetailView.inflate(context, viewGroup, z);
            oplusSeparateQSUserDetailViewInflate.setAdapter((UserDetailView.Adapter) provider.get());
            oplusSeparateQSUserDetailViewInflate.refreshAdapter();
            return oplusSeparateQSUserDetailViewInflate;
        }
        int i = OplusUserDetailView.$r8$clinit;
        OplusUserDetailView oplusUserDetailView = (OplusUserDetailView) LayoutInflater.from(context).inflate(R.layout.qs_user_detail, viewGroup, false);
        oplusUserDetailView.mUserDetailView = (UserDetailView) oplusUserDetailView.findViewById(R.id.user_detail_view);
        oplusUserDetailView.setAdapter((UserDetailView.Adapter) provider.get());
        oplusUserDetailView.mUserDetailView.mAdapter.refresh();
        return oplusUserDetailView;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public DetailAdapter.DetailHeightType getDetailHeightType() {
        return ((Boolean) this.mOplusSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue() ? DetailAdapter.DetailHeightType.CHANGE : DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public int getMetricsCategory() {
        return 125;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public Intent getSettingsIntent() {
        return this.USER_SETTINGS_INTENT;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public String getTag() {
        return "OplusUserDetailAdapter";
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public CharSequence getTitle() {
        return this.mContext.getString(R.string.quick_settings_user_switcher_title);
    }
}
