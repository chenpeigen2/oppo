package com.android.systemui.personalcontext;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Parcelable;
import android.service.personalcontext.PersonalContextManager;
import android.service.personalcontext.RenderToken;
import android.service.personalcontext.insight.PublishedContextInsight;
import android.service.personalcontext.insight.PublishedContextInsightWrapper;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutofillAttributionStartable extends BroadcastReceiver implements CoreStartable {
    public static final String ACTION_ATTRIBUTION_TRIGGERED = "action_attribution_triggered";
    public static final Companion Companion = new Companion();
    public static final String EXTRA_AUTOFILL_INSIGHT = "autofill_insight";
    public static final String EXTRA_INSIGHT_INDEX = "insight_index";
    public static final String EXTRA_RENDER_TOKEN = "render_token";
    private static final String TAG = "AutofillAttributionStar";
    private final BroadcastDispatcher broadcastDispatcher;
    private final PersonalContextManager personalContextManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Intent getAttributionIntent(Context context, PublishedContextInsight publishedContextInsight, RenderToken renderToken, int i) {
            return new Intent(AutofillAttributionStartable.ACTION_ATTRIBUTION_TRIGGERED).setPackage(context.getPackageName()).putExtra(AutofillAttributionStartable.EXTRA_AUTOFILL_INSIGHT, (Parcelable) new PublishedContextInsightWrapper(publishedContextInsight)).putExtra(AutofillAttributionStartable.EXTRA_RENDER_TOKEN, (Parcelable) renderToken).putExtra(AutofillAttributionStartable.EXTRA_INSIGHT_INDEX, i).addFlags(1073741824);
        }
    }

    public AutofillAttributionStartable(BroadcastDispatcher broadcastDispatcher, PersonalContextManager personalContextManager) {
        this.broadcastDispatcher = broadcastDispatcher;
        this.personalContextManager = personalContextManager;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!Intrinsics.areEqual(intent.getAction(), ACTION_ATTRIBUTION_TRIGGERED)) {
            Log.e(TAG, "onReceive: invalid action " + intent.getAction());
            return;
        }
        if (this.personalContextManager == null) {
            Log.e(TAG, "onReceive: personalContextManager not present on device");
            return;
        }
        PublishedContextInsightWrapper publishedContextInsightWrapper = (PublishedContextInsightWrapper) intent.getParcelableExtra(EXTRA_AUTOFILL_INSIGHT, PublishedContextInsightWrapper.class);
        RenderToken renderToken = (RenderToken) intent.getParcelableExtra(EXTRA_RENDER_TOKEN, RenderToken.class);
        int intExtra = intent.getIntExtra(EXTRA_INSIGHT_INDEX, 0);
        if (publishedContextInsightWrapper != null && renderToken != null && intent.hasExtra(EXTRA_INSIGHT_INDEX)) {
            this.personalContextManager.reportInsightEvent(publishedContextInsightWrapper.getPublishedContextInsight(), (intExtra << 16) | 6, renderToken);
            return;
        }
        Log.e(TAG, "onReceive: insight (" + publishedContextInsightWrapper + "), render token (" + renderToken + "), or index not found");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.personalContextManager == null) {
            return;
        }
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this, new IntentFilter(ACTION_ATTRIBUTION_TRIGGERED), null, null, 0, 60);
    }
}
