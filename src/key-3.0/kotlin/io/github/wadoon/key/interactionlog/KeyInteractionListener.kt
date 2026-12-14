/* This file is part of key-interactionlog.
 * key-interactionlog is licensed under the GNU General Public License Version 2
 * SPDX-License-Identifier: GPL-2.0-only
 */
package io.github.wadoon.key.interactionlog

import de.uka.ilkd.key.control.InteractionListener
import de.uka.ilkd.key.proof.Goal
import de.uka.ilkd.key.proof.Node
import de.uka.ilkd.key.proof.Proof
import org.key_project.prover.engine.ProofSearchInformation

/**
 * Compatibility layer for the KeY 3.0 interaction listener API.
 */
interface KeyInteractionListener : InteractionListener {
    /**
     * Records an auto mode run with its summary information.
     */
    fun onAutoMode(
        initialGoals: List<Node>,
        proof: Proof,
        infoMessage: String?,
        timeInMillis: Long,
        appliedRuleAppsCount: Int,
        errorMessage: String?,
        nrClosedGoals: Int,
    )

    override fun runAutoMode(initialGoals: List<Node>, proof: Proof, info: ProofSearchInformation<Proof, Goal>) {
        onAutoMode(
            initialGoals,
            proof,
            info.reason(),
            info.time,
            info.numberOfAppliedRuleApps,
            info.exception?.message,
            info.numberOfClosedGoals,
        )
    }
}
