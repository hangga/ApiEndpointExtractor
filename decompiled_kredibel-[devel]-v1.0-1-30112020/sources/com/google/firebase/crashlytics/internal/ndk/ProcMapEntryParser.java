package com.google.firebase.crashlytics.internal.ndk;

import com.google.firebase.crashlytics.internal.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class ProcMapEntryParser {
    private static final Pattern MAP_REGEX = Pattern.compile("\\s*(\\p{XDigit}+)-\\s*(\\p{XDigit}+)\\s+(.{4})\\s+\\p{XDigit}+\\s+.+\\s+\\d+\\s+(.*)");

    private ProcMapEntryParser() {
    }

    static ProcMapEntry parse(String str) {
        Matcher matcher = MAP_REGEX.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        try {
            long jLongValue = Long.valueOf(matcher.group(1), 16).longValue();
            return new ProcMapEntry(jLongValue, Long.valueOf(matcher.group(2), 16).longValue() - jLongValue, matcher.group(3), matcher.group(4));
        } catch (Exception unused) {
            Logger.getLogger().d("Could not parse map entry: " + str);
            return null;
        }
    }
}
