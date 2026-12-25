package com.oplus.systemui.qs.user.separate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.android.systemui.R;
import com.android.systemui.qs.tiles.UserDetailView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSeparateQSUserDetailView extends NestedScrollView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSUserDetailView";
    private UserDetailView mUserDetailView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSeparateQSUserDetailView inflate(Context context, ViewGroup viewGroup, boolean z) {
            OplusSeparateQSUserDetailView oplusSeparateQSUserDetailView = (OplusSeparateQSUserDetailView) LayoutInflater.from(context).inflate(R.layout.oplus_separate_qs_user_detail, viewGroup, z);
            oplusSeparateQSUserDetailView.mUserDetailView = (UserDetailView) oplusSeparateQSUserDetailView.findViewById(R.id.qs_userDetailView);
            return oplusSeparateQSUserDetailView;
        }
    }

    public /* synthetic */ OplusSeparateQSUserDetailView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final OplusSeparateQSUserDetailView inflate(Context context, ViewGroup viewGroup, boolean z) {
        return Companion.inflate(context, viewGroup, z);
    }

    public final void refreshAdapter() {
        UserDetailView userDetailView = this.mUserDetailView;
        if (userDetailView != null) {
            userDetailView.mAdapter.refresh();
        }
    }

    public final void setAdapter(UserDetailView.Adapter adapter) {
        UserDetailView userDetailView = this.mUserDetailView;
        if (userDetailView != null) {
            userDetailView.setAdapter(adapter);
        }
    }

    public OplusSeparateQSUserDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusSeparateQSUserDetailView(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusSeparateQSUserDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
