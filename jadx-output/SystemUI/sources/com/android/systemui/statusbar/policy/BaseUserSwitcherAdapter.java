package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.BaseAdapter;
import com.android.systemui.R;
import com.android.systemui.qs.user.UserSwitchDialogController$DialogShower;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.legacyhelper.ui.LegacyUserUiHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class BaseUserSwitcherAdapter extends BaseAdapter {
    public static final Companion Companion = new Companion();
    private static final Lazy disabledUserAvatarColorFilter$delegate = LazyKt__LazyJVMKt.lazy(new BaseUserSwitcherAdapter$$ExternalSyntheticLambda0());
    private final UserSwitcherController controller;

    public BaseUserSwitcherAdapter(UserSwitcherController userSwitcherController) {
        this.controller = userSwitcherController;
        userSwitcherController.addAdapter(new WeakReference<>(this));
    }

    public static final ColorFilter getDisabledUserAvatarColorFilter() {
        return Companion.getDisabledUserAvatarColorFilter();
    }

    public static final Drawable getIconDrawable(Context context, UserRecord userRecord) {
        return Companion.getIconDrawable(context, userRecord);
    }

    public final UserSwitcherController getController() {
        return this.controller;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return getUsers().size();
    }

    @Override // android.widget.Adapter
    public UserRecord getItem(int i) {
        return getUsers().get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    public String getName(Context context, UserRecord userRecord, boolean z) {
        return LegacyUserUiHelper.getUserRecordName(context, userRecord, this.controller.isGuestUserAutoCreated(), this.controller.isGuestUserResetting(), z);
    }

    public List<UserRecord> getUsers() {
        ArrayList<UserRecord> users = this.controller.getUsers();
        ArrayList arrayList = new ArrayList();
        int size = users.size();
        int i = 0;
        while (i < size) {
            UserRecord userRecord = users.get(i);
            i++;
            UserRecord userRecord2 = userRecord;
            if (!this.controller.isKeyguardShowing() || !userRecord2.isRestricted) {
                if (this.controller.isUserSwitcherEnabled() || userRecord2.isCurrent) {
                    arrayList.add(userRecord);
                }
            }
        }
        return arrayList;
    }

    public final void onUserListItemClicked(UserRecord userRecord, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        this.controller.onUserListItemClicked(userRecord, userSwitchDialogController$DialogShower);
    }

    public final void refresh() {
        this.controller.refreshUsers();
    }

    public final void onUserListItemClicked(UserRecord userRecord) {
        onUserListItemClicked(userRecord, null);
    }

    public static final Drawable getIconDrawable(Context context, UserRecord userRecord, boolean z) {
        return Companion.getIconDrawable(context, userRecord, z);
    }

    public String getName(Context context, UserRecord userRecord) {
        return getName(context, userRecord, false);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getDisabledUserAvatarColorFilter$annotations() {
        }

        public final ColorFilter getDisabledUserAvatarColorFilter() {
            return (ColorFilter) BaseUserSwitcherAdapter.disabledUserAvatarColorFilter$delegate.getValue();
        }

        public final Drawable getIconDrawable(Context context, UserRecord userRecord, boolean z) {
            boolean z2 = userRecord.isAddUser;
            Drawable drawable = context.getDrawable((z2 && z) ? R.drawable.ic_account_circle_filled : z2 ? R.drawable.ic_add : userRecord.isGuest ? R.drawable.ic_account_circle : userRecord.isAddSupervisedUser ? R.drawable.ic_add_supervised_user : userRecord.isManageUsers ? R.drawable.ic_manage_users : R.drawable.ic_avatar_user);
            if (drawable != null) {
                return drawable;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }

        public final Drawable getIconDrawable(Context context, UserRecord userRecord) {
            return BaseUserSwitcherAdapter.getIconDrawable(context, userRecord, false);
        }
    }
}
