package com.android.systemui.qs.tiles;

import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.android.systemui.R;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.PseudoGridView;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.ui.dialog.DialogShowerImpl;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class UserDetailView extends PseudoGridView {
    public Adapter mAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Adapter extends BaseUserSwitcherAdapter implements View.OnClickListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final Context mContext;
        public final UserSwitcherController mController;
        public View mCurrentUserView;
        public DialogShowerImpl mDialogShower;
        public final FalsingManager mFalsingManager;
        public final UiEventLogger mUiEventLogger;

        public Adapter(Context context, UserSwitcherController userSwitcherController, UiEventLogger uiEventLogger, FalsingManager falsingManager) {
            super(userSwitcherController);
            this.mContext = context;
            this.mController = userSwitcherController;
            this.mUiEventLogger = uiEventLogger;
            this.mFalsingManager = falsingManager;
        }

        @Override // com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter
        public List<UserRecord> getUsers() {
            return (List) super.getUsers().stream().filter(new UserDetailView$Adapter$$ExternalSyntheticLambda0()).collect(Collectors.toList());
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            UserInfo userInfo;
            UserRecord item = getItem(i);
            Context context = viewGroup.getContext();
            int i2 = UserDetailItemView.$r8$clinit;
            if (!(view instanceof UserDetailItemView)) {
                view = LayoutInflater.from(context).inflate(R.layout.qs_user_detail_item, viewGroup, false);
            }
            UserDetailItemView userDetailItemView = (UserDetailItemView) view;
            boolean z = item.isCurrent;
            boolean z2 = item.isGuest;
            boolean z3 = item.isSwitchToEnabled;
            if (!z || z2) {
                userDetailItemView.setOnClickListener(this);
            } else {
                userDetailItemView.setOnClickListener(null);
                userDetailItemView.setClickable(false);
            }
            String name = getName(this.mContext, item);
            Bitmap bitmap = item.picture;
            Context context2 = this.mContext;
            if (bitmap == null) {
                Drawable iconDrawable = BaseUserSwitcherAdapter.getIconDrawable(context2, item);
                iconDrawable.setTint(context2.getResources().getColor(z ? R.color.qs_user_switcher_selected_avatar_icon_color : !z3 ? R.color.GM2_grey_600 : R.color.qs_user_switcher_avatar_icon_color, context2.getTheme()));
                userDetailItemView.bind((z2 || (userInfo = item.info) == null) ? -10000 : userInfo.id, name, new LayerDrawable(new Drawable[]{context2.getDrawable(z ? R.drawable.bg_avatar_selected : R.drawable.qs_bg_avatar), iconDrawable}).mutate());
            } else {
                CircleFramedDrawable circleFramedDrawable = new CircleFramedDrawable(item.picture, (int) context2.getResources().getDimension(R.dimen.qs_framed_avatar_size));
                circleFramedDrawable.setColorFilter(z3 ? null : BaseUserSwitcherAdapter.getDisabledUserAvatarColorFilter());
                UserInfo userInfo2 = item.info;
                if (userInfo2 != null) {
                    userDetailItemView.bind(userInfo2.id, name, circleFramedDrawable);
                }
            }
            userDetailItemView.setActivated(z);
            userDetailItemView.setSelected(z);
            userDetailItemView.setDisabledByAdmin(item.enforcedAdmin != null);
            userDetailItemView.setEnabled(z3);
            UserSwitcherController.setSelectableAlpha(userDetailItemView);
            if (z) {
                this.mCurrentUserView = userDetailItemView;
            }
            userDetailItemView.setTag(item);
            return userDetailItemView;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.mFalsingManager.isFalseTap(1)) {
                return;
            }
            Trace.beginSection("UserDetailView.Adapter#onClick");
            UserRecord userRecord = (UserRecord) view.getTag();
            RestrictedLockUtils.EnforcedAdmin enforcedAdmin = userRecord.enforcedAdmin;
            if (enforcedAdmin != null) {
                this.mController.startActivity(RestrictedLockUtils.getShowAdminSupportDetailsIntent$1(enforcedAdmin));
            } else if (userRecord.isSwitchToEnabled) {
                MetricsLogger.action(this.mContext, 156);
                this.mUiEventLogger.log(QSUserSwitcherEvent.QS_USER_SWITCH);
                if (!userRecord.isAddUser && !userRecord.isRestricted && userRecord.enforcedAdmin == null) {
                    View view2 = this.mCurrentUserView;
                    if (view2 != null) {
                        view2.setActivated(false);
                    }
                    view.setActivated(true);
                }
                onUserListItemClicked(userRecord, this.mDialogShower);
            }
            Trace.endSection();
        }
    }

    public UserDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setAdapter(Adapter adapter) {
        this.mAdapter = adapter;
        PseudoGridView.ViewGroupAdapterBridge viewGroupAdapterBridge = new PseudoGridView.ViewGroupAdapterBridge();
        viewGroupAdapterBridge.mViewGroup = new WeakReference(this);
        viewGroupAdapterBridge.mAdapter = adapter;
        viewGroupAdapterBridge.mReleased = false;
        adapter.registerDataSetObserver(viewGroupAdapterBridge);
        viewGroupAdapterBridge.refresh();
        VarHandle.storeStoreFence();
    }
}
