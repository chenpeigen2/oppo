package androidx.compose.runtime.tooling;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.composer.GroupSourceInformation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ComposeStackTraceBuilder {
    private final List<ComposeStackTraceFrame> _trace = new ArrayList();

    public final boolean appendGroupSourceInformation(int i, GroupSourceInformation groupSourceInformation, Object obj) {
        ArrayList<Object> groups = groupSourceInformation.getGroups();
        boolean z = false;
        if (groups != null) {
            int size = groups.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj2 = groups.get(i2);
                if (!(obj2 instanceof Anchor)) {
                    if (!(obj2 instanceof GroupSourceInformation)) {
                        Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(obj2, "Unexpected child source info "));
                        break;
                    }
                    if (appendGroupSourceInformation(i, (GroupSourceInformation) obj2, obj)) {
                        appendTraceFrame(groupSourceInformation.getKey(), groupSourceInformation, obj2);
                        return true;
                    }
                } else if (obj2.equals(obj)) {
                    appendTraceFrame(groupSourceInformation.getKey(), groupSourceInformation, obj2);
                    return true;
                }
                i2++;
            }
        } else {
            if (!groupSourceInformation.getClosed()) {
                appendTraceFrame(i, groupSourceInformation, null);
                return true;
            }
            int dataStartOffset = groupSourceInformation.getDataStartOffset();
            int dataEndOffset = groupSourceInformation.getDataEndOffset();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((dataStartOffset <= iIntValue && iIntValue < dataEndOffset) || (dataStartOffset == dataEndOffset && dataStartOffset == number.intValue())) {
                    z = true;
                }
                if (z) {
                    appendTraceFrame(groupSourceInformation.getKey(), groupSourceInformation, null);
                }
                return z;
            }
        }
        return false;
    }

    public final void appendTraceFrame(int i, GroupSourceInformation groupSourceInformation, Object obj) {
        ComposeStackTraceFrame composeStackTraceFrame;
        String sourceInformation;
        String sourceInformation2;
        String sourceInformation3;
        SourceInformation sourceInformation4 = (groupSourceInformation == null || (sourceInformation3 = groupSourceInformation.getSourceInformation()) == null) ? null : SourceInformationKt.parseSourceInformation(sourceInformation3);
        if (sourceInformation4 == null) {
            composeStackTraceFrame = new ComposeStackTraceFrame(i, null, null);
        } else if (obj == null) {
            composeStackTraceFrame = new ComposeStackTraceFrame(i, sourceInformation4, null);
        } else {
            ArrayList<Object> groups = groupSourceInformation.getGroups();
            int i2 = 0;
            if (groups != null) {
                int size = groups.size();
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj2 = groups.get(i4);
                    if (Intrinsics.areEqual(obj2, obj)) {
                        break;
                    }
                    GroupSourceInformation groupSourceInformationSourceInformationOf = sourceInformationOf(obj2);
                    if (groupSourceInformationSourceInformationOf != null && ((groupSourceInformationSourceInformationOf.getKey() == -127 || (groupSourceInformationSourceInformationOf.getKey() == 0 && (obj2 instanceof Anchor) && groupKeyOf((Anchor) obj2) == -127)) && groupSourceInformationSourceInformationOf.getSourceInformation() == null)) {
                        ArrayList<Object> groups2 = groupSourceInformationSourceInformationOf.getGroups();
                        if (groups2 != null) {
                            int size2 = groups2.size();
                            for (int i5 = 0; i5 < size2; i5++) {
                                GroupSourceInformation groupSourceInformationSourceInformationOf2 = sourceInformationOf(groups2.get(i5));
                                if (groupSourceInformationSourceInformationOf2 != null && (sourceInformation2 = groupSourceInformationSourceInformationOf2.getSourceInformation()) != null && StringsKt__StringsJVMKt.startsWith(sourceInformation2, "C", false)) {
                                    i3++;
                                }
                            }
                        }
                    } else if (groupSourceInformationSourceInformationOf != null && (sourceInformation = groupSourceInformationSourceInformationOf.getSourceInformation()) != null && StringsKt__StringsJVMKt.startsWith(sourceInformation, "C", false)) {
                        i3++;
                    }
                }
                i2 = i3;
            }
            composeStackTraceFrame = new ComposeStackTraceFrame(i, sourceInformation4, Integer.valueOf(i2));
        }
        this._trace.add(composeStackTraceFrame);
    }

    public abstract int groupKeyOf(Anchor anchor);

    public final void processEdge(int i, Object obj, GroupSourceInformation groupSourceInformation, Object obj2) {
        if (groupSourceInformation != null || Intrinsics.areEqual(obj, Composer.Companion.getEmpty())) {
            if (obj2 == null || groupSourceInformation == null) {
                appendTraceFrame(i, groupSourceInformation, null);
            } else {
                if (appendGroupSourceInformation(i, groupSourceInformation, obj2) || groupSourceInformation.getClosed()) {
                    return;
                }
                appendTraceFrame(i, groupSourceInformation, obj2);
            }
        }
    }

    public abstract GroupSourceInformation sourceInformationOf(Anchor anchor);

    public final GroupSourceInformation sourceInformationOf(Object obj) {
        if (obj instanceof Anchor) {
            return sourceInformationOf((Anchor) obj);
        }
        if (obj instanceof GroupSourceInformation) {
            return (GroupSourceInformation) obj;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(obj, "Unexpected child source info "));
        return null;
    }

    public final List<ComposeStackTraceFrame> trace() {
        return this._trace;
    }
}
