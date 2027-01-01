/* This file is part of key-interactionlog.
 * key-interactionlog is licensed under the GNU General Public License Version 2
 * SPDX-License-Identifier: GPL-2.0-only
 */
package io.github.wadoon.key.interactionlog.model

import de.uka.ilkd.key.proof.Goal
import de.uka.ilkd.key.proof.Proof
import org.key_project.prover.engine.ProofSearchInformation

/**
 * Compatibility alias for KEY 3.0.x, where [ProofSearchInformation] still
 * carries the two type parameters `<P : ProofObject<G>, G : ProofGoal<G>>`.
 */
internal typealias KeyProofSearchInformation = ProofSearchInformation<Proof, Goal>
