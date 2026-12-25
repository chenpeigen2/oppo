package com.android.wm.shell.hierarchy.utils;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.window.WindowContainerToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshotKt;
import com.android.wm.shell.hierarchy.updates.SavedContainerState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.flashback.base.Repository;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HierarchyDebugUtils {
    public static final Companion Companion = new Companion(null);
    private static final String UNDERLINE = "\u001b[4m";
    private static final String RED = "\u001b[31m";
    private static final String GREEN = "\u001b[32m";
    private static final String YELLOW = "\u001b[33m";
    private static final String PURPLE = "\u001b[35m";
    private static final String WHITE = "\u001b[37m";
    private static final String NONE = "\u001b[0m";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void dumpContainer$default(Companion companion, Container container, HierarchySnapshot hierarchySnapshot, int i, Object obj) {
            if ((i & 2) != 0) {
                hierarchySnapshot = HierarchySnapshotKt.getEMPTY_SNAPSHOT();
            }
            companion.dumpContainer(container, hierarchySnapshot);
        }

        public static /* synthetic */ void dumpHierarchy$default(Companion companion, ContainerHierarchy containerHierarchy, HierarchySnapshot hierarchySnapshot, int i, Object obj) {
            if ((i & 2) != 0) {
                hierarchySnapshot = HierarchySnapshotKt.getEMPTY_SNAPSHOT();
            }
            companion.dumpHierarchy(containerHierarchy, hierarchySnapshot);
        }

        public static /* synthetic */ String dumpToString$default(Companion companion, Container container, Container container2, String str, boolean z, HierarchySnapshot hierarchySnapshot, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            String str3 = str;
            if ((i & 8) != 0) {
                z = true;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                hierarchySnapshot = HierarchySnapshotKt.getEMPTY_SNAPSHOT();
            }
            HierarchySnapshot hierarchySnapshot2 = hierarchySnapshot;
            if ((i & 32) != 0) {
                str2 = null;
            }
            return companion.dumpToString(container, container2, str3, z2, hierarchySnapshot2, str2);
        }

        public static /* synthetic */ String getHierarchyDump$default(Companion companion, ContainerHierarchy containerHierarchy, HierarchySnapshot hierarchySnapshot, int i, Object obj) {
            if ((i & 2) != 0) {
                hierarchySnapshot = HierarchySnapshotKt.getEMPTY_SNAPSHOT();
            }
            return companion.getHierarchyDump(containerHierarchy, hierarchySnapshot);
        }

        public final String capitalize(String str) {
            if (str.length() <= 0) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            char cCharAt = str.charAt(0);
            sb.append((Object) (Character.isLowerCase(cCharAt) ? CharsKt__CharKt.titlecase(cCharAt) : String.valueOf(cCharAt)));
            sb.append(str.substring(1));
            return sb.toString();
        }

        public final void dumpContainer(Container container, HierarchySnapshot hierarchySnapshot) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "%s", new Object[]{dumpToString(container, container, "", true, hierarchySnapshot, getWHITE())});
        }

        public final void dumpHierarchy(ContainerHierarchy containerHierarchy, HierarchySnapshot hierarchySnapshot) {
            dumpContainer(containerHierarchy.getRoot(), hierarchySnapshot);
        }

        public final String dumpToString(Container container, Container container2, String str, boolean z, HierarchySnapshot hierarchySnapshot, String str2) {
            String strM;
            Companion companion;
            String strM2;
            String string;
            String strM3 = str;
            HierarchySnapshot hierarchySnapshot2 = hierarchySnapshot;
            HierarchyChangeFlags changes = hierarchySnapshot2.getChanges(container2);
            SavedContainerState savedContainerState = !changes.isEmpty() ? (SavedContainerState) MapsKt__MapsKt.getValue(hierarchySnapshot2.getSnapshots(), container2) : null;
            String str3 = str2 == null ? "" : str2;
            String none = str2 != null ? getNONE() : "";
            String purple = str2 != null ? getPURPLE() : "";
            String none2 = str2 != null ? getNONE() : "";
            if (container2.getMode() != null) {
                Mode mode = container2.getMode();
                mode.getClass();
                strM = CursorUtil$$ExternalSyntheticOutline0.m(" ", purple, mode.getId(), none2);
            } else {
                strM = "";
            }
            if (changes.isEmpty()) {
                companion = this;
                strM2 = "";
            } else {
                companion = this;
                strM2 = FileProvider$$ExternalSyntheticOutline0.m(" changes=", companion.flagsToStr(changes));
            }
            String strM4 = FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("", strM3, Intrinsics.areEqual(container, container2) ? "" : z ? "└──" : "├──", str3, container2.getName()), none, strM, strM2, OplusKeyguardSimInputViewController.LINE_BREAKS);
            if (!Intrinsics.areEqual(container, container2)) {
                strM3 = z ? Bundler$$ExternalSyntheticOutline0.m(strM3, "   ") : Bundler$$ExternalSyntheticOutline0.m(strM3, "│  ");
            }
            if (savedContainerState == null || changes.isOnlyChildrenChange()) {
                string = strM4 + strM3 + container2.getProps() + OplusKeyguardSimInputViewController.LINE_BREAKS;
            } else {
                String yellow = companion.getYELLOW();
                String none3 = companion.getNONE();
                ContainerProperties props = savedContainerState.getProps();
                StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(strM4, strM3, yellow, "(from)", none3);
                sbM.append(" ");
                sbM.append(props);
                sbM.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                String string2 = sbM.toString();
                String yellow2 = companion.getYELLOW();
                String none4 = companion.getNONE();
                ContainerProperties props2 = container2.getProps();
                StringBuilder sbM2 = FontRequest$$ExternalSyntheticOutline0.m(string2, strM3, yellow2, "  (to)", none4);
                sbM2.append(" ");
                sbM2.append(props2);
                sbM2.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                string = sbM2.toString();
            }
            String str4 = string + strM3 + container2.getSurface() + OplusKeyguardSimInputViewController.LINE_BREAKS;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (savedContainerState != null && !savedContainerState.getChildren().isEmpty()) {
                arrayList2.addAll(CollectionsKt___CollectionsKt.minus((Iterable) savedContainerState.getChildren(), (Iterable) CollectionsKt___CollectionsKt.toSet(container2.getChildren())));
                arrayList3.addAll(CollectionsKt___CollectionsKt.minus((Iterable) container2.getChildren(), (Iterable) CollectionsKt___CollectionsKt.toSet(savedContainerState.getChildren())));
                for (Container container3 : savedContainerState.getChildren()) {
                    if (container2.getChildren().contains(container3) && container2.getChildren().indexOf(container3) != savedContainerState.getChildren().indexOf(container3)) {
                        arrayList.add(container3);
                    }
                }
            }
            if (!container2.getChildren().isEmpty()) {
                List<Container> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) container2.getChildren());
                String strConcat = str4;
                int i = 0;
                for (Container container4 : listPlus) {
                    int i2 = i + 1;
                    String white = companion.getWHITE();
                    if (arrayList2.contains(container4)) {
                        white = companion.getRED();
                    } else if (arrayList.contains(container4)) {
                        white = companion.getYELLOW();
                    } else if (arrayList3.contains(container4)) {
                        white = companion.getGREEN();
                    }
                    String str5 = white;
                    String str6 = strM3;
                    strConcat = (strConcat + companion.dumpToString(container, container4, str6, i == listPlus.size() - 1, hierarchySnapshot2, str5)).concat(OplusKeyguardSimInputViewController.LINE_BREAKS);
                    companion = this;
                    hierarchySnapshot2 = hierarchySnapshot;
                    strM3 = str6;
                    i = i2;
                }
                str4 = strConcat;
            }
            return StringsKt__StringsKt.trimEnd(str4).toString();
        }

        public final String flagsToStr(HierarchyChangeFlags hierarchyChangeFlags) {
            String strValueOf;
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int iNextSetBit = hierarchyChangeFlags.nextSetBit(0);
            while (iNextSetBit != -1) {
                arrayList.add(Integer.valueOf(iNextSetBit));
                iNextSetBit = hierarchyChangeFlags.nextSetBit(iNextSetBit + 1);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == 301) {
                    strValueOf = "insets";
                } else if (iIntValue == 401) {
                    strValueOf = "task desc";
                } else if (iIntValue != 402) {
                    switch (iIntValue) {
                        case 1:
                            strValueOf = "parent";
                            break;
                        case 2:
                            strValueOf = "mode";
                            break;
                        case 3:
                            strValueOf = "children";
                            break;
                        case 4:
                            strValueOf = "bounds";
                            break;
                        case 5:
                            strValueOf = "rot";
                            break;
                        case 6:
                            strValueOf = "winMode";
                            break;
                        case 7:
                            strValueOf = "visibility";
                            break;
                        default:
                            switch (iIntValue) {
                                case 201:
                                    strValueOf = Repository.FUNC_REQUEST_FOCUS;
                                    break;
                                case 202:
                                    strValueOf = "user";
                                    break;
                                case HierarchySnapshot.CHANGED_USER_PROFILES /* 203 */:
                                    strValueOf = "userProfiles";
                                    break;
                                case 204:
                                    strValueOf = SeparateQSStatisicUtil.VALUE_KEYGUARD;
                                    break;
                                case 205:
                                    strValueOf = "isFolded";
                                    break;
                                default:
                                    strValueOf = String.valueOf(iIntValue);
                                    break;
                            }
                    }
                } else {
                    strValueOf = "pip params";
                }
                arrayList2.add(strValueOf);
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ",", "(", ")", null, 56);
        }

        public final String getGREEN() {
            return HierarchyDebugUtils.GREEN;
        }

        public final String getHierarchyDump(ContainerHierarchy containerHierarchy, HierarchySnapshot hierarchySnapshot) {
            return dumpToString(containerHierarchy.getRoot(), containerHierarchy.getRoot(), "", true, hierarchySnapshot, getWHITE());
        }

        public final String getNONE() {
            return HierarchyDebugUtils.NONE;
        }

        public final String getPURPLE() {
            return HierarchyDebugUtils.PURPLE;
        }

        public final String getRED() {
            return HierarchyDebugUtils.RED;
        }

        public final String getUNDERLINE() {
            return HierarchyDebugUtils.UNDERLINE;
        }

        public final String getWHITE() {
            return HierarchyDebugUtils.WHITE;
        }

        public final String getYELLOW() {
            return HierarchyDebugUtils.YELLOW;
        }

        public final int rotationToDegrees(int i) {
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 90;
            }
            if (i == 2) {
                return 180;
            }
            if (i != 3) {
                return i;
            }
            return 270;
        }

        public final String tokenToString(WindowContainerToken windowContainerToken) {
            return FileProvider$$ExternalSyntheticOutline0.m("@", StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(windowContainerToken.toString(), (CharSequence) "WCT{android.os.BinderProxy@"), (CharSequence) "WCT{android.os.Binder@"), (CharSequence) "}"));
        }

        private Companion() {
        }
    }
}
