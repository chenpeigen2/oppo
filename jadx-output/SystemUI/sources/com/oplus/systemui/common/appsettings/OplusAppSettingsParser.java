package com.oplus.systemui.common.appsettings;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAppSettingsParser {
    public static final OplusAppSettingsParser INSTANCE = new OplusAppSettingsParser();
    private static final LinearParseResult EMPTY = new LinearParseResult(null, 0, null, CollectionsKt__CollectionsKt.emptyList());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LinearParseResult {
        private final List<String> extraTokens;
        public final long flag;
        private final String sourcePackage;
        private final String targetPackage;

        public LinearParseResult(String str, long j, String str2, List<String> list) {
            this.sourcePackage = str;
            this.flag = j;
            this.targetPackage = str2;
            this.extraTokens = list;
        }

        public final String component1() {
            return this.sourcePackage;
        }

        public final String component3() {
            return this.targetPackage;
        }

        public final List<String> component4() {
            return this.extraTokens;
        }

        public final LinearParseResult copy(String str, long j, String str2, List<String> list) {
            return new LinearParseResult(str, j, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LinearParseResult)) {
                return false;
            }
            LinearParseResult linearParseResult = (LinearParseResult) obj;
            return Intrinsics.areEqual(this.sourcePackage, linearParseResult.sourcePackage) && this.flag == linearParseResult.flag && Intrinsics.areEqual(this.targetPackage, linearParseResult.targetPackage) && Intrinsics.areEqual(this.extraTokens, linearParseResult.extraTokens);
        }

        public final List<String> getExtraTokens() {
            return this.extraTokens;
        }

        public final long getFlag() {
            return this.flag;
        }

        public final String getSourcePackage() {
            return this.sourcePackage;
        }

        public final String getTargetPackage() {
            return this.targetPackage;
        }

        public final int hashCode() {
            String str = this.sourcePackage;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.flag);
            String str2 = this.targetPackage;
            return this.extraTokens.hashCode() + ((iM + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.sourcePackage;
            String str2 = this.targetPackage;
            List<String> list = this.extraTokens;
            StringBuilder sbM = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(this.flag, "LinearParseResult(sourcePackage=", str, ", flag=");
            sbM.append(", targetPackage=");
            sbM.append(str2);
            sbM.append(", extraTokens=");
            sbM.append(list);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public final LinearParseResult parseLinearValue(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return EMPTY;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        if (!stringTokenizer.hasMoreTokens()) {
            return EMPTY;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (!stringTokenizer.hasMoreTokens()) {
            return new LinearParseResult(strNextToken, 0L, null, CollectionsKt__CollectionsKt.emptyList());
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(stringTokenizer.nextToken());
        long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
        String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return new LinearParseResult(strNextToken, jLongValue, strNextToken2, arrayList);
    }
}
