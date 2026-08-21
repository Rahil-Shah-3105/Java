package com.thealgorithms.greedyalgorithms;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of the Gale-Shapley Algorithm for Stable Matching.
 * Problem link: https://en.wikipedia.org/wiki/Stable_marriage_problem
 */
public final class GaleShapley {
private static final Logger log = LoggerFactory.getLogger(GaleShapley.class);

    private GaleShapley() {
	log.debug(">>> Entering GaleShapley()");
    }

    /**
     * Function to find stable matches between men and women.
     *
     * @param womenPrefs A map containing women's preferences where each key is a woman and the value is an array of men in order of preference.
     * @param menPrefs   A map containing men's preferences where each key is a man and the value is an array of women in order of preference.
     * @return A map containing stable matches where the key is a woman and the value is her matched man.
     */
    public static Map<String, String> stableMatch(Map<String, LinkedList<String>> womenPrefs, Map<String, LinkedList<String>> menPrefs) {
		log.debug(">>> Entering stableMatch(womenPrefs={},menPrefs={})", womenPrefs, menPrefs);
        // Initialize all men as free
        Map<String, String> engagements = new HashMap<>();
		log.debug("stableMatch(womenPrefs={},menPrefs={}): engagements → {}", womenPrefs, menPrefs, engagements);
        LinkedList<String> freeMen = new LinkedList<>(menPrefs.keySet());
		log.debug("stableMatch(womenPrefs={},menPrefs={}): freeMen → {}", womenPrefs, menPrefs, freeMen);

        // While there are free men
        while (!freeMen.isEmpty()) {
            String man = freeMen.poll(); // Get the first free man
			log.debug("stableMatch(womenPrefs={},menPrefs={}): man → {}", womenPrefs, menPrefs, man);
            LinkedList<String> manPref = menPrefs.get(man); // Get the preferences of the man
			log.debug("stableMatch(womenPrefs={},menPrefs={}): manPref → {}", womenPrefs, menPrefs, manPref);

            // Check if manPref is null or empty
            if (manPref == null || manPref.isEmpty()) {
                continue; // Skip if no preferences
            }

            // Propose to the first woman in the man's preference list
            String woman = manPref.poll();
			log.debug("stableMatch(womenPrefs={},menPrefs={}): woman → {}", womenPrefs, menPrefs, woman);
            String fiance = engagements.get(woman);
			log.debug("stableMatch(womenPrefs={},menPrefs={}): fiance → {}", womenPrefs, menPrefs, fiance);

            // If the woman is not engaged, engage her with the current man
            if (fiance == null) {
                engagements.put(woman, man);
            } else {
                // If the woman prefers the current man over her current fiance
                LinkedList<String> womanPrefList = womenPrefs.get(woman);
				log.debug("stableMatch(womenPrefs={},menPrefs={}): womanPrefList → {}", womenPrefs, menPrefs, womanPrefList);

                // Check if womanPrefList is null
                if (womanPrefList == null) {
                    continue; // Skip if no preferences for the woman
                }

                if (womanPrefList.indexOf(man) < womanPrefList.indexOf(fiance)) {
                    engagements.put(woman, man);
                    freeMen.add(fiance); // Previous fiance becomes free
                } else {
                    // Woman rejects the new proposal, the man remains free
                    freeMen.add(man);
                }
            }
        }
		log.debug("<<< Exiting stableMatch(womenPrefs={},menPrefs={})", womenPrefs, menPrefs);
        return engagements; // Return the stable matches
    }
}
