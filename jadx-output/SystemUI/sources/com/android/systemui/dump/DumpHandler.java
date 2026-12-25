package com.android.systemui.dump;

import android.os.Trace;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.dump.DumpsysEntry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DumpHandler {
    public static final Companion Companion = new Companion();
    public static final String DUMPSYS_DUMPABLE_DIVIDER = "----------------------------------------------------------------------------";
    public static final String PRIORITY_ARG = "--dump-priority";
    public static final String PRIORITY_ARG_CRITICAL = "CRITICAL";
    public static final String PRIORITY_ARG_NORMAL = "NORMAL";
    public static final String PROTO = "--proto";
    public static final String TAG = "DumpHandler";
    private final SystemUIConfigDumpable config;
    private final DumpManager dumpManager;
    private final LogBufferEulogizer logBufferEulogizer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final DumpsysEntry access$findBestTargetMatch(Companion companion, Collection collection, String str) {
            Object obj;
            companion.getClass();
            Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(collection);
            DumpHandler$Companion$$ExternalSyntheticLambda0 dumpHandler$Companion$$ExternalSyntheticLambda0 = new DumpHandler$Companion$$ExternalSyntheticLambda0(1);
            dumpHandler$Companion$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            Iterator<Object> it = SequencesKt___SequencesKt.filter(sequenceAsSequence, dumpHandler$Companion$$ExternalSyntheticLambda0).iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    int length = ((DumpsysEntry) next).getName().length();
                    do {
                        Object next2 = it.next();
                        int length2 = ((DumpsysEntry) next2).getName().length();
                        if (length > length2) {
                            next = next2;
                            length = length2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            return (DumpsysEntry) obj;
        }

        public static final boolean access$matchesAny(Companion companion, DumpsysEntry dumpsysEntry, Collection collection) {
            companion.getClass();
            Collection<String> collection2 = collection;
            if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                for (String str : collection2) {
                    DumpHandler.Companion.getClass();
                    if (StringsKt__StringsJVMKt.endsWith(dumpsysEntry.getName(), str, false)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public static void dumpBuffer(DumpsysEntry.LogBufferEntry logBufferEntry, PrintWriter printWriter, int i) {
            Trace.beginSection(StringsKt___StringsKt.take(logBufferEntry.getName(), 127));
            preamble(logBufferEntry, printWriter);
            long jCurrentTimeMillis = System.currentTimeMillis();
            logBufferEntry.getBuffer().dump(printWriter, i);
            footer(printWriter, logBufferEntry, System.currentTimeMillis() - jCurrentTimeMillis);
            Trace.endSection();
        }

        public static void dumpDumpable(DumpsysEntry.DumpableEntry dumpableEntry, PrintWriter printWriter, String[] strArr) {
            Trace.beginSection(StringsKt___StringsKt.take(dumpableEntry.getName(), 127));
            preamble(dumpableEntry, printWriter);
            long jCurrentTimeMillis = System.currentTimeMillis();
            dumpableEntry.getDumpable().dump(printWriter, strArr);
            footer(printWriter, dumpableEntry, System.currentTimeMillis() - jCurrentTimeMillis);
            Trace.endSection();
        }

        public static void dumpTableBuffer(DumpsysEntry.TableLogBufferEntry tableLogBufferEntry, PrintWriter printWriter, String[] strArr) {
            Trace.beginSection(StringsKt___StringsKt.take(tableLogBufferEntry.getName(), 127));
            preamble(tableLogBufferEntry, printWriter);
            long jCurrentTimeMillis = System.currentTimeMillis();
            tableLogBufferEntry.getTable().dump(printWriter, strArr);
            footer(printWriter, tableLogBufferEntry, System.currentTimeMillis() - jCurrentTimeMillis);
            Trace.endSection();
        }

        public static void footer(PrintWriter printWriter, DumpsysEntry dumpsysEntry, long j) {
            if (dumpsysEntry instanceof DumpsysEntry.DumpableEntry) {
                printWriter.println();
                DumpsysEntry.DumpableEntry dumpableEntry = (DumpsysEntry.DumpableEntry) dumpsysEntry;
                printWriter.print(dumpableEntry.getPriority());
                printWriter.print(" dump took ");
                printWriter.print(j);
                printWriter.print("ms -- ");
                printWriter.print(dumpableEntry.getName());
                if (dumpableEntry.getPriority() == DumpPriority.CRITICAL && j > 25) {
                    printWriter.print(" -- warning: individual dump time exceeds 5% of total CRITICAL dump time!");
                }
                printWriter.println();
            }
        }

        public static void preamble(DumpsysEntry dumpsysEntry, PrintWriter printWriter) {
            if ((dumpsysEntry instanceof DumpsysEntry.DumpableEntry) || (dumpsysEntry instanceof DumpsysEntry.TableLogBufferEntry)) {
                printWriter.println();
                printWriter.println(dumpsysEntry.getName() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                printWriter.println(DumpHandler.DUMPSYS_DUMPABLE_DIVIDER);
                return;
            }
            if (!(dumpsysEntry instanceof DumpsysEntry.LogBufferEntry)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            printWriter.println();
            printWriter.println();
            printWriter.println("BUFFER " + ((DumpsysEntry.LogBufferEntry) dumpsysEntry).getName() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            printWriter.println(DumpHandler.DUMPSYS_DUMPABLE_DIVIDER);
        }

        public final void dump(DumpsysEntry dumpsysEntry, PrintWriter printWriter) {
            if (dumpsysEntry instanceof DumpsysEntry.DumpableEntry) {
                dumpDumpable((DumpsysEntry.DumpableEntry) dumpsysEntry, printWriter, new String[0]);
                return;
            }
            if (dumpsysEntry instanceof DumpsysEntry.LogBufferEntry) {
                dumpBuffer((DumpsysEntry.LogBufferEntry) dumpsysEntry, printWriter, 0);
            } else if (dumpsysEntry instanceof DumpsysEntry.TableLogBufferEntry) {
                dumpTableBuffer((DumpsysEntry.TableLogBufferEntry) dumpsysEntry, printWriter, new String[0]);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }

        public final void dumpEntries(Collection<? extends DumpsysEntry> collection, PrintWriter printWriter) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                DumpHandler.Companion.dump((DumpsysEntry) it.next(), printWriter);
            }
        }
    }

    public DumpHandler(DumpManager dumpManager, LogBufferEulogizer logBufferEulogizer, SystemUIConfigDumpable systemUIConfigDumpable) {
        this.dumpManager = dumpManager;
        this.logBufferEulogizer = logBufferEulogizer;
        this.config = systemUIConfigDumpable;
    }

    public static void listOrDumpEntries(Collection collection, PrintWriter printWriter, ParsedArgs parsedArgs) {
        if (parsedArgs.getListOnly()) {
            listTargetNames(collection, printWriter);
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dump((DumpsysEntry) it.next(), printWriter, parsedArgs);
        }
    }

    public static void listTargetNames(Collection collection, PrintWriter printWriter) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            printWriter.println(((DumpsysEntry) it.next()).getName());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.systemui.dump.ParsedArgs parseArgs(java.lang.String[] r9) throws java.lang.NumberFormatException, com.android.systemui.dump.ArgParseException {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler.parseArgs(java.lang.String[]):com.android.systemui.dump.ParsedArgs");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.io.FileDescriptor r20, java.io.PrintWriter r21, java.lang.String[] r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler.dump(java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void dumpCritical(PrintWriter printWriter, ParsedArgs parsedArgs) {
        for (DumpsysEntry.DumpableEntry dumpableEntry : this.dumpManager.getDumpables()) {
            if (dumpableEntry.getPriority() == DumpPriority.CRITICAL) {
                Companion companion = Companion;
                String[] rawArgs = parsedArgs.getRawArgs();
                companion.getClass();
                Companion.dumpDumpable(dumpableEntry, printWriter, rawArgs);
            }
        }
    }

    public final void dumpNormal(PrintWriter printWriter, ParsedArgs parsedArgs) {
        for (DumpsysEntry.DumpableEntry dumpableEntry : this.dumpManager.getDumpables()) {
            Companion companion = Companion;
            String[] rawArgs = parsedArgs.getRawArgs();
            companion.getClass();
            Companion.dumpDumpable(dumpableEntry, printWriter, rawArgs);
        }
        for (DumpsysEntry.LogBufferEntry logBufferEntry : this.dumpManager.getLogBuffers()) {
            Companion companion2 = Companion;
            int tailLength = parsedArgs.getTailLength();
            companion2.getClass();
            Companion.dumpBuffer(logBufferEntry, printWriter, tailLength);
        }
        for (DumpsysEntry.TableLogBufferEntry tableLogBufferEntry : this.dumpManager.getTableLogBuffers()) {
            Companion companion3 = Companion;
            String[] rawArgs2 = parsedArgs.getRawArgs();
            companion3.getClass();
            Companion.dumpTableBuffer(tableLogBufferEntry, printWriter, rawArgs2);
        }
        this.logBufferEulogizer.readEulogyIfPresent(printWriter);
    }

    public static void dump(DumpsysEntry dumpsysEntry, PrintWriter printWriter, ParsedArgs parsedArgs) {
        if (dumpsysEntry instanceof DumpsysEntry.DumpableEntry) {
            Companion companion = Companion;
            String[] rawArgs = parsedArgs.getRawArgs();
            companion.getClass();
            Companion.dumpDumpable((DumpsysEntry.DumpableEntry) dumpsysEntry, printWriter, rawArgs);
            return;
        }
        if (dumpsysEntry instanceof DumpsysEntry.LogBufferEntry) {
            Companion companion2 = Companion;
            int tailLength = parsedArgs.getTailLength();
            companion2.getClass();
            Companion.dumpBuffer((DumpsysEntry.LogBufferEntry) dumpsysEntry, printWriter, tailLength);
            return;
        }
        if (dumpsysEntry instanceof DumpsysEntry.TableLogBufferEntry) {
            Companion companion3 = Companion;
            String[] rawArgs2 = parsedArgs.getRawArgs();
            companion3.getClass();
            Companion.dumpTableBuffer((DumpsysEntry.TableLogBufferEntry) dumpsysEntry, printWriter, rawArgs2);
            return;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
    }
}
