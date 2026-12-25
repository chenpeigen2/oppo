package com.android.systemui.flags;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FlagDependenciesBase implements CoreStartable {
    private final FeatureFlagsClassic featureFlags;
    private final Handler handler;
    private final List<Dependency> workingDependencies = new ArrayList();
    private List<Dependency> allDependencies = CollectionsKt__CollectionsKt.emptyList();
    private List<Dependency> unmetDependencies = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Dependency {
        public final boolean alphaEnabled;
        private final String alphaName;
        public final boolean betaEnabled;
        private final String betaName;
        public final boolean isMet;

        public Dependency(String str, boolean z, String str2, boolean z2) {
            this.alphaName = str;
            this.alphaEnabled = z;
            this.betaName = str2;
            this.betaEnabled = z2;
            this.isMet = !z || z2;
        }

        public final String shortUnmetString() {
            return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.alphaName, " DEPENDS ON ", this.betaName);
        }

        public String toString() {
            boolean z = this.isMet;
            boolean z2 = this.betaEnabled;
            boolean z3 = this.alphaEnabled;
            String str = !z ? "  [NOT MET]" : z3 ? "      [met]" : z2 ? "    [ready]" : "[not ready]";
            String str2 = z3 ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled";
            String str3 = z2 ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled";
            String str4 = this.alphaName;
            String str5 = this.betaName;
            StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(str, " ", str4, " (", str2);
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, ") DEPENDS ON ", str5, " (", str3);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Handler {
        default boolean getEnableDependencies() {
            return false;
        }

        default void onCollected(List<Dependency> list) {
        }

        void warnAboutBadFlagConfiguration(List<Dependency> list, List<Dependency> list2);
    }

    public FlagDependenciesBase(FeatureFlagsClassic featureFlagsClassic, Handler handler) {
        this.featureFlags = featureFlagsClassic;
        this.handler = handler;
    }

    public final void addDependency(FlagToken flagToken, FlagToken flagToken2) {
        if (this.handler.getEnableDependencies()) {
            this.workingDependencies.add(new Dependency(flagToken.getName(), flagToken.isEnabled, flagToken2.getName(), flagToken2.isEnabled));
        }
    }

    public abstract void defineDependencies();

    public final void dependsOn(UnreleasedFlag unreleasedFlag, UnreleasedFlag unreleasedFlag2) {
        addDependency(getToken(unreleasedFlag), getToken(unreleasedFlag2));
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        List<Dependency> list = this.allDependencies;
        indentingPrintWriterAsIndenting.append("allDependencies").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(list.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            List<Dependency> list2 = this.unmetDependencies;
            indentingPrintWriterAsIndenting.append("unmetDependencies").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(list2.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    indentingPrintWriterAsIndenting.println(it2.next());
                }
            } finally {
            }
        } finally {
        }
    }

    public final FlagToken getToken(UnreleasedFlag unreleasedFlag) {
        return new FlagToken(FileProvider$$ExternalSyntheticOutline0.m("classic.", unreleasedFlag.getName()), this.featureFlags.isEnabled(unreleasedFlag));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.handler.getEnableDependencies()) {
            defineDependencies();
            this.allDependencies = CollectionsKt___CollectionsKt.toList(this.workingDependencies);
            List<Dependency> list = this.workingDependencies;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((Dependency) obj).isMet) {
                    arrayList.add(obj);
                }
            }
            this.unmetDependencies = arrayList;
            this.workingDependencies.clear();
            this.handler.onCollected(this.allDependencies);
            if (this.unmetDependencies.isEmpty()) {
                return;
            }
            this.handler.warnAboutBadFlagConfiguration(this.allDependencies, this.unmetDependencies);
        }
    }

    public final void dependsOn(ReleasedFlag releasedFlag, UnreleasedFlag unreleasedFlag) {
        addDependency(getToken(releasedFlag), getToken(unreleasedFlag));
    }

    public final void dependsOn(ReleasedFlag releasedFlag, ReleasedFlag releasedFlag2) {
        addDependency(getToken(releasedFlag), getToken(releasedFlag2));
    }

    public final void dependsOn(FlagToken flagToken, UnreleasedFlag unreleasedFlag) {
        addDependency(flagToken, getToken(unreleasedFlag));
    }

    public final void dependsOn(FlagToken flagToken, ReleasedFlag releasedFlag) {
        addDependency(flagToken, getToken(releasedFlag));
    }

    public final void dependsOn(FlagToken flagToken, FlagToken flagToken2) {
        addDependency(flagToken, flagToken2);
    }

    public final FlagToken getToken(ReleasedFlag releasedFlag) {
        return new FlagToken(FileProvider$$ExternalSyntheticOutline0.m("classic.", releasedFlag.getName()), this.featureFlags.isEnabled(releasedFlag));
    }
}
