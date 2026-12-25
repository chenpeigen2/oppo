package com.oplus.systemui.qs.user;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;
import com.android.systemui.qs.tiles.UserDetailView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusUserDetailView extends NestedScrollView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public UserDetailView mUserDetailView;

    public OplusUserDetailView(Context context) {
        this(context, null);
    }

    public void setAdapter(UserDetailView.Adapter adapter) {
        this.mUserDetailView.setAdapter(adapter);
    }

    public OplusUserDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusUserDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
