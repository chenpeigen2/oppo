package com.oplus.flashback.model.bean;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.flashback.manager.FlavorsHelper;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RusItemInfo {
    public boolean isGame;
    private final String packageName;
    private String signatureDebug;
    private String signatureRelease;
    public boolean supportMultiViews;
    public boolean useWhiteListRule;
    public boolean userEnable;
    private final ArrayList<String> blackVersionList = new ArrayList<>();
    private final ArrayList<String> blackRegionList = new ArrayList<>();
    private final ArrayList<String> supportRegionList = new ArrayList<>();
    private final ConcurrentHashMap<String, RateLimitInfo> rateLimitInfos = new ConcurrentHashMap<>();

    public RusItemInfo(String str, boolean z, boolean z2, boolean z3) {
        this.packageName = str;
        this.supportMultiViews = z;
        this.userEnable = z2;
        this.useWhiteListRule = z3;
    }

    public final void addBlackRegion(String str) {
        this.blackRegionList.add(str);
    }

    public final void addBlackVersion(String str) {
        this.blackVersionList.add(str);
    }

    public final void addRateLimitInfo(RateLimitInfo rateLimitInfo) {
        this.rateLimitInfos.put(rateLimitInfo.getFuncName(), rateLimitInfo);
    }

    public final void addSupportRegion(String str) {
        this.supportRegionList.add(str);
    }

    public final String component1() {
        return this.packageName;
    }

    public final RusItemInfo copy(String str, boolean z, boolean z2, boolean z3) {
        return new RusItemInfo(str, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RusItemInfo)) {
            return false;
        }
        RusItemInfo rusItemInfo = (RusItemInfo) obj;
        return Intrinsics.areEqual(this.packageName, rusItemInfo.packageName) && this.supportMultiViews == rusItemInfo.supportMultiViews && this.userEnable == rusItemInfo.userEnable && this.useWhiteListRule == rusItemInfo.useWhiteListRule;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final ConcurrentHashMap<String, RateLimitInfo> getRateLimitInfos() {
        return this.rateLimitInfos;
    }

    public final String getSignatureDebug() {
        return this.signatureDebug;
    }

    public final String getSignatureRelease() {
        return this.signatureRelease;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        boolean z = this.supportMultiViews;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.userEnable;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.useWhiteListRule;
        return i4 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public final boolean isSupport(String str) {
        return regionCheck() && this.userEnable && !this.blackVersionList.contains(str);
    }

    public final boolean regionCheck() {
        ArrayList<String> arrayList = this.blackRegionList;
        FlavorsHelper flavorsHelper = FlavorsHelper.INSTANCE;
        if (arrayList.contains(flavorsHelper.getRegionMark())) {
            return false;
        }
        return this.supportRegionList.isEmpty() || this.supportRegionList.contains(flavorsHelper.getRegionMark());
    }

    public final void setIsGame(boolean z) {
        this.isGame = z;
    }

    public final void setSignatureDebug(String str) {
        this.signatureDebug = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = this.signatureDebug;
        str2.getClass();
        this.signatureDebug = StringsKt__StringsJVMKt.replace(str2, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, "", false).toUpperCase(Locale.US);
    }

    public final void setSignatureRelease(String str) {
        this.signatureRelease = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = this.signatureRelease;
        str2.getClass();
        this.signatureRelease = StringsKt__StringsJVMKt.replace(str2, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, "", false).toUpperCase(Locale.US);
    }

    public final void setUseWhiteListRule(boolean z) {
        this.useWhiteListRule = z;
    }

    public final void setUserEnable(boolean z) {
        this.userEnable = z;
    }

    public final String toShortString() {
        StringBuilder sb = new StringBuilder("RusItemInfo:{");
        sb.append(this.packageName);
        sb.append(", multiViews=");
        sb.append(this.supportMultiViews);
        sb.append(", userEnable=");
        sb.append(this.userEnable);
        sb.append(", useWhiteListRule=");
        sb.append(this.useWhiteListRule);
        sb.append(", isGame=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m("}", sb, this.isGame);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RusItemInfo:{");
        sb.append(this.packageName);
        sb.append(", multiViews=");
        sb.append(this.supportMultiViews);
        sb.append(", userEnable=");
        sb.append(this.userEnable);
        sb.append(", useWhiteListRule=");
        sb.append(this.useWhiteListRule);
        sb.append(", isGame=");
        sb.append(this.isGame);
        if (!this.blackVersionList.isEmpty()) {
            sb.append(", blackVersion:");
            sb.append(this.blackVersionList);
        }
        if (!this.blackRegionList.isEmpty()) {
            sb.append(", blackRegion:");
            sb.append(this.blackRegionList);
        }
        if (!this.supportRegionList.isEmpty()) {
            sb.append(", supportRegion:");
            sb.append(this.supportRegionList);
        }
        if (!this.rateLimitInfos.isEmpty()) {
            sb.append(", rateLimits:");
            sb.append(this.rateLimitInfos);
        }
        sb.append("}");
        return sb.toString();
    }
}
