package com.android.systemui.statusbar.events;

import android.content.Context;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyType;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrivacyEvent implements StatusEvent {
    private String contentDescription;
    private OngoingPrivacyChip privacyChip;
    public final boolean showAnimation;
    private final Function1 viewCreator;
    public boolean forceVisible = true;
    private List<PrivacyItem> privacyItems = CollectionsKt__CollectionsKt.emptyList();
    private List<PrivacyItem> filteredPrivacyItemsForChip = CollectionsKt__CollectionsKt.emptyList();

    /* renamed from: $r8$lambda$pJtIvvSQEa1ZphHC-RHx3jFiIYQ, reason: not valid java name */
    public static OngoingPrivacyChip m6740$r8$lambda$pJtIvvSQEa1ZphHCRHx3jFiIYQ(PrivacyEvent privacyEvent, Context context) {
        OngoingPrivacyChip ongoingPrivacyChip = new OngoingPrivacyChip(context, null, 0, 0, 14, null);
        ongoingPrivacyChip.setPrivacyList(privacyEvent.filteredPrivacyItemsForChip);
        ongoingPrivacyChip.setContentDescription(privacyEvent.getContentDescription());
        privacyEvent.privacyChip = ongoingPrivacyChip;
        return ongoingPrivacyChip;
    }

    public PrivacyEvent(boolean z) {
        this.showAnimation = z;
        PrivacyEvent$$ExternalSyntheticLambda0 privacyEvent$$ExternalSyntheticLambda0 = new PrivacyEvent$$ExternalSyntheticLambda0();
        privacyEvent$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewCreator = privacyEvent$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public String getContentDescription() {
        return this.contentDescription;
    }

    public final List<PrivacyItem> getFilteredPrivacyItemsForChip() {
        return this.filteredPrivacyItemsForChip;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getForceVisible() {
        return this.forceVisible;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public int getPriority() {
        return 100;
    }

    public final List<PrivacyItem> getPrivacyItems() {
        return this.privacyItems;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getShouldAnnounceAccessibilityEvent() {
        return false;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getShowAnimation() {
        return this.showAnimation;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public Function1 getViewCreator() {
        return this.viewCreator;
    }

    public final PrivacyEvent overrideShowAnimation(boolean z) {
        PrivacyEvent privacyEvent = new PrivacyEvent(z);
        privacyEvent.setPrivacyItems(this.privacyItems);
        privacyEvent.setContentDescription(getContentDescription());
        privacyEvent.privacyChip = this.privacyChip;
        return privacyEvent;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public void setForceVisible(boolean z) {
        this.forceVisible = z;
    }

    public final void setPrivacyItems(List<PrivacyItem> list) {
        PrivacyType dominantPrivacyType;
        List<PrivacyItem> listEmptyList;
        this.privacyItems = list;
        if (list.isEmpty() || (dominantPrivacyType = PrivacyConfig.Companion.getDominantPrivacyType(list)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((PrivacyItem) obj).getPrivacyType() == dominantPrivacyType) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                list = arrayList;
            }
            listEmptyList = list;
        }
        this.filteredPrivacyItemsForChip = listEmptyList;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean shouldUpdateFromEvent(StatusEvent statusEvent) {
        return (statusEvent instanceof PrivacyEvent) && ((PrivacyEvent) statusEvent).getForceVisible() && !getForceVisible();
    }

    public String toString() {
        return "PrivacyEvent(forceVisible=" + getForceVisible() + ", privacyItems=" + this.privacyItems + ", filteredPrivacyItemsForChip=" + this.filteredPrivacyItemsForChip + ", showAnimation=" + getShowAnimation() + ")";
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public void updateFromEvent(StatusEvent statusEvent) {
        if (statusEvent instanceof PrivacyEvent) {
            PrivacyEvent privacyEvent = (PrivacyEvent) statusEvent;
            setPrivacyItems(privacyEvent.privacyItems);
            setContentDescription(privacyEvent.getContentDescription());
            OngoingPrivacyChip ongoingPrivacyChip = this.privacyChip;
            if (ongoingPrivacyChip != null) {
                ongoingPrivacyChip.setContentDescription(privacyEvent.getContentDescription());
            }
            OngoingPrivacyChip ongoingPrivacyChip2 = this.privacyChip;
            if (ongoingPrivacyChip2 != null) {
                ongoingPrivacyChip2.setPrivacyList(this.filteredPrivacyItemsForChip);
            }
            if (privacyEvent.getForceVisible()) {
                setForceVisible(true);
            }
        }
    }
}
