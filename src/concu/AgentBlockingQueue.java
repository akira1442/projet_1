package concu;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import agent.*;

public class AgentBlockingQueue{

	private final List<Agent> list;
	private Lock lock = new ReentrantLock();


	public AgentBlockingQueue(List<Agent> list){

		this.list = list;
	}

	public AgentBlockingQueue(){

		this(new ArrayList<>());
	}

	public boolean add(Agent agent) {
		
		lock.lock();
		if (!list.add(agent)){

			return false;
		}
		lock.unlock();
		return true;
	}
}
