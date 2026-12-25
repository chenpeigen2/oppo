package com.oplus.systemui.qs.user;

import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.UserIcons;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.tiles.UserDetailView;
import com.android.systemui.statusbar.phone.UserAvatarView;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.data.source.UserRecord;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.qs.helper.UserSwitcherControllerHelper;
import com.oplus.systemui.qs.user.separate.OplusSeparateQSUserDetailItemView;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUserDetailItemAdapter extends UserDetailView.Adapter {
    public static final Companion Companion = new Companion();
    private Context context;
    private final int[] restrictedUserIds;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private UserSwitcherControllerHelper userSwitcherControllerHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusUserDetailItemAdapter(Context context, UserSwitcherController userSwitcherController, UiEventLogger uiEventLogger, FalsingManager falsingManager, UserSwitcherControllerHelper userSwitcherControllerHelper, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        super(context, userSwitcherController, uiEventLogger, falsingManager);
        this.context = context;
        this.userSwitcherControllerHelper = userSwitcherControllerHelper;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.restrictedUserIds = new int[]{OsBinderCacheUtils.getStudySpaceUserId(), OplusMultiUserManager.getInstance().getMultiSystemUserId(), 999};
    }

    @Override // com.android.systemui.qs.tiles.UserDetailView.Adapter, com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter
    public List<UserRecord> getUsers() {
        List<UserRecord> users = super.getUsers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : users) {
            UserInfo userInfo = ((UserRecord) obj).info;
            Integer numValueOf = userInfo != null ? Integer.valueOf(userInfo.id) : null;
            int[] iArr = this.restrictedUserIds;
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    int i2 = iArr[i];
                    if (numValueOf != null && numValueOf.intValue() == i2) {
                        break;
                    }
                    i++;
                } else if (numValueOf == null || !OplusMultiAppManager.getInstance().isMultiAppUserId(numValueOf.intValue())) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.qs.tiles.UserDetailView.Adapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        UserInfo userInfo;
        UserRecord item = getItem(i);
        if (((Boolean) this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue()) {
            OplusSeparateQSUserDetailItemView oplusSeparateQSUserDetailItemViewConvertOrInflate = OplusSeparateQSUserDetailItemView.Companion.convertOrInflate(viewGroup.getContext(), view, viewGroup);
            boolean z = item.isCurrent;
            if (!z || item.isGuest) {
                oplusSeparateQSUserDetailItemViewConvertOrInflate.setOnClickListener(this);
            } else {
                oplusSeparateQSUserDetailItemViewConvertOrInflate.setOnClickListener(null);
                oplusSeparateQSUserDetailItemViewConvertOrInflate.setClickable(false);
            }
            String name = getName(this.context, item);
            Bitmap bitmap = item.picture;
            if (bitmap == null) {
                UserSwitcherControllerHelper userSwitcherControllerHelper = this.userSwitcherControllerHelper;
                Context context = this.context;
                userSwitcherControllerHelper.getClass();
                oplusSeparateQSUserDetailItemViewConvertOrInflate.bind(name, UserIcons.convertToBitmap(UserSwitcherControllerHelper.getDrawable(context, item)), item);
            } else {
                oplusSeparateQSUserDetailItemViewConvertOrInflate.bind(name, bitmap, item);
            }
            oplusSeparateQSUserDetailItemViewConvertOrInflate.setActivated(z);
            oplusSeparateQSUserDetailItemViewConvertOrInflate.setDisabledByAdmin(item.enforcedAdmin != null);
            oplusSeparateQSUserDetailItemViewConvertOrInflate.setEnabled(item.isSwitchToEnabled);
            oplusSeparateQSUserDetailItemViewConvertOrInflate.setAlpha(oplusSeparateQSUserDetailItemViewConvertOrInflate.isEnabled() ? 1.0f : 0.38f);
            if (z) {
                this.mCurrentUserView = oplusSeparateQSUserDetailItemViewConvertOrInflate;
            }
            oplusSeparateQSUserDetailItemViewConvertOrInflate.setTag(item);
            oplusSeparateQSUserDetailItemViewConvertOrInflate.updateViewColor();
            return oplusSeparateQSUserDetailItemViewConvertOrInflate;
        }
        Context context2 = viewGroup.getContext();
        int i2 = OplusUserDetailItemView.$r8$clinit;
        OplusUserDetailItemView oplusUserDetailItemView = view instanceof OplusUserDetailItemView ? (OplusUserDetailItemView) view : (OplusUserDetailItemView) LayoutInflater.from(context2).inflate(R.layout.status_bar_qs_user_detail_item, viewGroup, false);
        boolean z2 = item.isCurrent;
        boolean z3 = item.isGuest;
        if (!z2 || z3) {
            oplusUserDetailItemView.setOnClickListener(this);
        } else {
            oplusUserDetailItemView.setOnClickListener(null);
            oplusUserDetailItemView.setClickable(false);
        }
        String name2 = getName(this.context, item);
        Bitmap bitmap2 = item.picture;
        if (bitmap2 == null) {
            UserSwitcherControllerHelper userSwitcherControllerHelper2 = this.userSwitcherControllerHelper;
            Context context3 = this.context;
            userSwitcherControllerHelper2.getClass();
            Bitmap bitmapConvertToBitmap = UserIcons.convertToBitmap(UserSwitcherControllerHelper.getDrawable(context3, item));
            int i3 = (z3 || (userInfo = item.info) == null) ? -10000 : userInfo.id;
            oplusUserDetailItemView.mName.setText(name2);
            UserAvatarView userAvatarView = oplusUserDetailItemView.mAvatar;
            userAvatarView.mDrawable.setIcon(bitmapConvertToBitmap);
            userAvatarView.mDrawable.setBadgeIfManagedUser(i3, userAvatarView.getContext());
            if (i3 == 0) {
                oplusUserDetailItemView.setAdminTagEnable(true);
            }
        } else {
            UserInfo userInfo2 = item.info;
            if (userInfo2 != null) {
                UserSwitcherControllerHelper userSwitcherControllerHelper3 = this.userSwitcherControllerHelper;
                Context context4 = this.context;
                userSwitcherControllerHelper3.getClass();
                Bitmap bitmapConvertToBitmap2 = UserIcons.convertToBitmap(new LayerDrawable(new Drawable[]{context4.getDrawable(R.drawable.status_bar_qs_user_bg_avatar), new BitmapDrawable(context4.getResources(), bitmap2)}));
                int i4 = userInfo2.id;
                oplusUserDetailItemView.mName.setText(name2);
                UserAvatarView userAvatarView2 = oplusUserDetailItemView.mAvatar;
                userAvatarView2.mDrawable.setIcon(bitmapConvertToBitmap2);
                userAvatarView2.mDrawable.setBadgeIfManagedUser(i4, userAvatarView2.getContext());
                if (i4 == 0) {
                    oplusUserDetailItemView.setAdminTagEnable(true);
                }
            }
        }
        oplusUserDetailItemView.setActivated(z2);
        oplusUserDetailItemView.setDisabledByAdmin(item.enforcedAdmin != null);
        oplusUserDetailItemView.setEnabled(item.isSwitchToEnabled);
        oplusUserDetailItemView.setAlpha(oplusUserDetailItemView.isEnabled() ? 1.0f : 0.38f);
        if (z2) {
            this.mCurrentUserView = oplusUserDetailItemView;
        }
        oplusUserDetailItemView.setTag(item);
        oplusUserDetailItemView.updateViewColor();
        return oplusUserDetailItemView;
    }
}
