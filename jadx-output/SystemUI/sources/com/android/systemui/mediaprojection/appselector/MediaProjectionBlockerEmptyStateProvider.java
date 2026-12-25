package com.android.systemui.mediaprojection.appselector;

import android.content.Context;
import android.os.UserHandle;
import com.android.internal.app.AbstractMultiProfilePagerAdapter;
import com.android.internal.app.ResolverListAdapter;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionBlockerEmptyStateProvider implements AbstractMultiProfilePagerAdapter.EmptyStateProvider {
    private final Context context;
    private final UserHandle hostAppHandle;
    private final UserHandle personalProfileHandle;
    private final ScreenCaptureDevicePolicyResolver policyResolver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.MediaProjectionBlockerEmptyStateProvider$getEmptyState$1, reason: invalid class name */
    public final class AnonymousClass1 implements AbstractMultiProfilePagerAdapter.EmptyState {
        public /* synthetic */ int $subtitle;
        public /* synthetic */ MediaProjectionBlockerEmptyStateProvider this$0;

        public String getSubtitle() {
            return this.this$0.context.getResources().getString(this.$subtitle);
        }

        public String getTitle() {
            return this.this$0.context.getResources().getString(R.string.screen_capturing_disabled_by_policy_dialog_title);
        }

        public final void onEmptyStateShown() {
        }

        public final boolean shouldSkipDataRebuild() {
            return true;
        }
    }

    public MediaProjectionBlockerEmptyStateProvider(UserHandle userHandle, UserHandle userHandle2, ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver, Context context) {
        this.hostAppHandle = userHandle;
        this.personalProfileHandle = userHandle2;
        this.policyResolver = screenCaptureDevicePolicyResolver;
        this.context = context;
    }

    public AbstractMultiProfilePagerAdapter.EmptyState getEmptyState(ResolverListAdapter resolverListAdapter) {
        boolean zIsScreenCaptureAllowed = this.policyResolver.isScreenCaptureAllowed(resolverListAdapter.getUserHandle(), this.hostAppHandle);
        int i = Intrinsics.areEqual(this.hostAppHandle, this.personalProfileHandle) ? android.R.string.volume_icon_description_media : android.R.string.volume_icon_description_notification;
        if (zIsScreenCaptureAllowed) {
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$subtitle = i;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
