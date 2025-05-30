/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.coilcombiner.planning;

import com.coilcombiner.bean.PlanDetail;
import com.coilcombiner.bean.PlanOutputDetail;

/**
 *
 * @author Administrator
 */
public interface OptimizationService<T> {

	PlanOutputDetail<T> callEngine(PlanDetail planDetail);
}
